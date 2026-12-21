    package com.task.app.model;

    import jakarta.persistence.*;

    @Entity
    public class Task {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        public long id;
        @Column(nullable = false,length = 100)
        public String title;
        public String discription;
        public boolean isCompleted;

        public long getId() {
            return id;
        }

        public void setDiscription(String discription) {
            this.discription = discription;
        }

        public String getDiscription() {
            return discription;
        }

        public void setTitel(String titel) {
            this.title = titel;
        }

        public String getTitel() {
            return title;
        }

        public void setCompleted(boolean completed) {
            isCompleted = completed;
        }

        public boolean isCompleted() {
            return isCompleted;
        }
    }
