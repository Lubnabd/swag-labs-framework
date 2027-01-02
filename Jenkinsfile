
pipeline {
    agent any

    tools {
        maven 'Maven'
        jdk 'JDK21'
    }

    options {
        skipDefaultCheckout()
    }

    parameters {
        choice(
            name: 'SUITE',
            choices: ['testng.xml', 'testng-smoke.xml', 'testng-parallel.xml'],
            description: 'Select the TestNG suite'
        )

        choice(
            name: 'BROWSER',
            choices: ['chrome', 'edge'],
            description: 'Select the browser'
        )

        booleanParam(
            name: 'HEADLESS',
            defaultValue: true,
            description: 'Run browser in headless mode'
        )
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean test-compile'
            }
        }

        stage('Test') {
            steps {
                sh """
                    mvn test \
                    -DsuiteXmlFile=${params.SUITE} \
                    -Dbrowser=${params.BROWSER} \
                    -Dheadless=${params.HEADLESS}
                """
            }
        }
    }

    post {
        always {
            script {
                if (fileExists('target/surefire-reports/testng-results.xml')) {
                    junit 'target/surefire-reports/TEST-*.xml'
                }

                if (fileExists('target/allure-results')) {
                    allure(
                        includeProperties: false,
                        reportBuildPolicy: 'ALWAYS',
                        results: [[path: 'target/allure-results']]
                    )
                }
            }
        }
    }
}
