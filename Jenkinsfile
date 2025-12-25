pipeline {
    // Jenkins'e bu işi herhangi bir boş makinede (agent) yapabileceğini söyler
    agent any

    stages {
        stage('Hazırlık') {
            steps {
                echo 'GitHub\'dan gelen kodlar kontrol ediliyor...'
            }
        }

        stage('URL Testi (JUnit)') {
            steps {
                // Bu komut Maven aracılığıyla yazdığın JUnit testini tetikler
                // Eğer test fail olursa (yani siteye erişilemezse) pipeline burada durur
                sh 'mvn test'
            }
        }

        stage('Deploy') {
            // Sadece bir önceki stage (test) hatasız biterse bu stage çalışır
            steps {
                echo 'TEBRİKLER: URL erişilebilir durumda. Uygulama yayına alınıyor...'
            }
        }
    }

    post {
        always {
            echo 'İşlem tamamlandı.'
        }
        success {
            echo 'Pipeline başarıyla sonuçlandı!'
        }
        failure {
            echo 'Pipeline HATA verdi! Testler geçemediği için Deploy yapılmadı.'
        }
    }
}