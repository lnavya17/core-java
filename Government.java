class Government {
    private String competitiveExamNames[] = new String[9];
    int index;

    public boolean addExam(String exam) {
        boolean isAdded = false;

        if (exam != null && !exam.isEmpty()) {
            competitiveExamNames[index++] = exam;
            isAdded = true;
        } else {
            System.out.println("Enter valid name");
        }

        return isAdded;
    }

    public void getExams() {
        for (String e : competitiveExamNames) {
            if (e != null) {
                System.out.println(e);
            }
        }
    }

    public String getExamByIndex(int index) {
        String exam = null;

        if (index < competitiveExamNames.length) {
            exam = competitiveExamNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return exam;
    }

    public int getIndexByExam(String exam) {
        int indexValue = 0;

        for (String e : competitiveExamNames) {
            if (exam != null && !exam.isEmpty()) {
                if (exam != e) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid exam: " + exam);
            }
        }

        return indexValue;
    }

    public boolean updateExam(String existingExam, String updatedExam) {
        boolean isUpdated = false;

        for (int i = 0; i < competitiveExamNames.length; i++) {
            if (updatedExam != null && !updatedExam.isEmpty()) {
                if (competitiveExamNames[i] == existingExam) {
                    competitiveExamNames[i] = updatedExam;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating exam");
            }
        }

        if (!isUpdated) {
            System.out.println("Exam not found in array");
        }

        return isUpdated;
    }

    public boolean deleteExam(String examToDelete) {
        boolean isDeleted = false;

        if (examToDelete != null && !examToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (competitiveExamNames[i] != null && competitiveExamNames[i].equals(examToDelete)) {
                    for (int j = i; j < index - 1; j++) {
                        competitiveExamNames[j] = competitiveExamNames[j + 1];
                    }
                    competitiveExamNames[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Exam not found: " + examToDelete);
            }

        } else {
            System.out.println("Invalid exam: " + examToDelete);
        }

        return isDeleted;
    }
}