def call() {
    return [
        DOCKER_BACKEND_IMAGE: "asadbashir7755/wanderlust_backend",
        ACCESS_COOKIE_MAXAGE: "3600000",
        ACCESS_TOKEN_EXPIRES_IN: "1h",
        REFRESH_COOKIE_MAXAGE: "120000",
        REFRESH_TOKEN_EXPIRES_IN: "7d",
        BACKEND_PORT_HOST: "8000",
        BACKEND_PORT_CONTAINER: "8000",
        BACKEND_IMAGE_TAG: "latest",

        FRONTEND_IMAGE_TAG: "latest",
        DOCKER_FRONTEND_IMAGE: "asadbashir7755/wanderlust_frontend",
        FRONTEND_PORT_HOST: "80",
        FRONTEND_PORT_CONTAINER: "80",
        MONGO_INITDB_DATABASE: "wanderlust"
    ]
}
