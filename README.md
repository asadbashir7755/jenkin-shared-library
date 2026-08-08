# Jenkins Shared Library

Reusable pipeline steps for my Jenkins builds. Pulling these out of individual
Jenkinsfiles means a stage is one line instead of twenty, and fixing a step fixes
it everywhere.

Used by
[wanderlust-jenkins-cicd](https://github.com/asadbashir7755/wanderlust-jenkins-cicd).

Portfolio: [committodeploy.dev](https://committodeploy.dev)

## Layout

Jenkins shared libraries have a fixed structure. Global functions go in `vars/`
and the filename becomes the step name you can call from any pipeline.

```
vars/
  clone.groovy
  backend_test.groovy
  docker_build.groovy
  docker_push.groovy
  envconfig.groovy
  hello.groovy
```

## The steps

| Step | Call it like | What it does |
|---|---|---|
| clone | `clone(url, branch)` | Checks out a repo at a branch |
| backend_test | `backend_test()` | Runs `npm ci`, then `test:unit` and `test:integration` in `backend/` |
| docker_build | `docker_build()` | Builds the backend and frontend images at the same time |
| docker_push | `docker_push()` | Logs into Docker Hub with the `dockerhublogin` credential and pushes |
| envconfig | `envconfig()` | Returns the image names, ports and token settings the deploy stage writes into `.env` |
| hello | `hello()` | Prints a line. Useful for checking the library actually resolves |

`docker_build` runs both image builds at once using Groovy's `parallel`. That is
where most of the time saving in the pipeline comes from.

## Registering it

Go to Manage Jenkins, then System, then Global Pipeline Libraries.

| Field | Value |
|---|---|
| Name | `jenkins-shared-library` |
| Default version | `main` |
| Retrieval method | Modern SCM, Git |
| Project repository | `git@github.com:asadbashir7755/jenkins-shared-library.git` |

## Using it

```groovy
@Library('jenkins-shared-library') _

pipeline {
    agent { label 'ubuntuagent' }

    stages {
        stage('Checkout') {
            steps { clone('https://github.com/asadbashir7755/wanderlust-jenkins-cicd.git', 'main') }
        }
        stage('Test')  { steps { backend_test() } }
        stage('Build') { steps { docker_build() } }
        stage('Push')  { steps { docker_push() } }
    }
}
```

The trailing underscore after `@Library(...)` is required. It imports the
library's steps into the script scope.

## Requirements

- A Jenkins agent with Docker and Node.js on the PATH
- A `dockerhublogin` username and password credential in Jenkins
- Image names and ports are set in `envconfig.groovy`. Change them there rather
  than in each pipeline.
