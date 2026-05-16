def call(String appName, String environment = 'dev') {
    echo "Building ${appName} for ${environment} environment"
    sh 'echo Build started...'
    sh 'echo Build complete!'
}
