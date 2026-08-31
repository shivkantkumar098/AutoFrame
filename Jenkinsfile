pipeline {
    agent any

    parameters {
        choice(name: 'BROWSER',  choices: ['chrome', 'firefox', 'edge'],  description: 'Browser to run tests on')
        choice(name: 'ENV',      choices: ['qa', 'staging'],               description: 'Target environment')
        choice(name: 'SUITE',    choices: ['regression', 'smoke', 'grid'], description: 'TestNG suite to execute')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Run in headless mode')
    }

    environment {
        ALLURE_RESULTS = 'target/allure-results'
        MAVEN_OPTS     = '-Xmx1024m'
    }

    tools {
        maven 'Maven-3.9'
        jdk   'JDK-11'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/shivkantkumar098/AutoFrame.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile -q'
            }
        }

        stage('Test') {
            steps {
                sh """
                    mvn test \\
                        -Dbrowser=${params.BROWSER} \\
                        -Denv=${params.ENV} \\
                        -Dsuite=${params.SUITE} \\
                        -Dheadless=${params.HEADLESS} \\
                        -Dfailsafe.rerunFailingTestsCount=1
                """
            }
            post {
                always {
                    // Preserve raw results for Allure even when tests fail
                    archiveArtifacts artifacts: 'target/allure-results/**', allowEmptyArchive: true
                    archiveArtifacts artifacts: 'test-output/screenshots/**/*.png', allowEmptyArchive: true
                }
            }
        }

        stage('Allure Report') {
            steps {
                allure([
                    includeProperties: true,
                    jdk              : '',
                    properties       : [],
                    reportBuildPolicy: 'ALWAYS',
                    results          : [[path: "${ALLURE_RESULTS}"]]
                ])
            }
        }
    }

    post {
        failure {
            emailext(
                subject: "FAILED: AutoFrame [${params.SUITE}] on ${params.BROWSER} — Build #${env.BUILD_NUMBER}",
                body   : "Build failed. Allure report: ${env.BUILD_URL}allure",
                to     : 'shivkant.kumar@example.com'
            )
        }
        success {
            echo "All tests passed. Allure: ${env.BUILD_URL}allure"
        }
    }
}
