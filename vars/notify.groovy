def call(String status, String appName) {
    if (status == 'SUCCESS') {
        echo "✅ ${appName} build SUCCESS"
    } else {
        echo "❌ ${appName} build FAILED"
    }
}
