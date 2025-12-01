def call(){
  echo "Docker images push starting..."
  withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhublogin',
                        usernameVariable: 'USER',
                        passwordVariable: 'PASS'
                    )
                ]) {

                    sh '''
                        docker login -u $USER -p $PASS

                        # Tag images correctly using your dockerhub username
                        docker tag $DOCKER_BACKEND_IMAGE $DOCKER_BACKEND_IMAGE:$BACKEND_IMAGE_TAG
                        docker tag $DOCKER_FRONTEND_IMAGE $DOCKER_FRONTEND_IMAGE:$FRONTEND_IMAGE_TAG

                        # Push images
                        docker push $DOCKER_BACKEND_IMAGE:$BACKEND_IMAGE_TAG
                        docker push $DOCKER_FRONTEND_IMAGE:$FRONTEND_IMAGE_TAG
                    '''
                }
  echo "Docker images pushed successfully."
}
