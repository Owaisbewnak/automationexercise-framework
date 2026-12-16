pipeline {
    agent any

    // If Jenkins uses Global Tool Configuration, uncomment and match names:
    // tools { maven 'Maven-3.9' jdk 'JDK-11' }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    parameters {
        booleanParam(
            name: 'RUN_JSON_SUITE',
            defaultValue: false,
            description: 'Run Rediff-style JSON data-driven E2E suite'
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
                script {
                    if (isUnix()) {
                        sh 'mvn -B -DskipTests clean test-compile'
                    } else {
                        bat 'mvn -B -DskipTests clean test-compile'
                    }
                }
            }
        }

        stage('UI + API Tests') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn -B clean test -Dheadless=true'
                    } else {
                        bat 'mvn -B clean test -Dheadless=true'
                    }
                }
            }
        }

        stage('JSON Data-Driven Suite') {
            when {
                expression { params.RUN_JSON_SUITE }
            }
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn -B test -Pjson-suite -Dheadless=true'
                    } else {
                        bat 'mvn -B test -Pjson-suite -Dheadless=true'
                    }
                }
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'reports/**,test-output/**', allowEmptyArchive: true
        }
    }
}