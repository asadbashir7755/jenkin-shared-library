def call() {
    echo "Starting docker build..."

    parallel(
        BuildBackend: {
            stage('BackendBuild') {
                echo "Starting docker backend build..."
                sh "docker build -t ${env.DOCKER_BACKEND_IMAGE} ./backend"
            }
        },
        BuildFrontend: {
            stage('FrontendBuild') {
                echo "Starting docker frontend build..."
                sh "docker build -t ${env.DOCKER_FRONTEND_IMAGE} -f frontend/Dockerfile ."
            }
        }
    )

    echo "Docker images build complete."
}
