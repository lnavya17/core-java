class Petroleum {
    private String items[] = new String[15];
    int index;

    public boolean add(String val) {
        boolean isAdded = false;

        if (val != null && !val.isEmpty()) {
            items[index++] = val;
            isAdded = true;
        } else {
            System.out.println("Enter valid value");
        }
        return isAdded;
    }

    public void getAll() {
        for (String v : items) {
            if (v != null) System.out.println(v);
        }
    }

    public int search(String val) {
        for (int i = 0; i < items.length; i++) {
            if (val != null && val.equals(items[i])) {
                return i;
            }
        }
        return -1;
    }

    public boolean update(String oldVal, String newVal) {
        boolean isUpdated = false;

        if (newVal != null && !newVal.isEmpty()) {
            for (int i = 0; i < items.length; i++) {
                if (items[i] != null && items[i].equals(oldVal)) {
                    items[i] = newVal;
                    isUpdated = true;
                }
            }
        } else {
            System.out.println("Invalid new value");
        }

        if (!isUpdated) System.out.println("Value not found");
        return isUpdated;
    }

    public boolean delete(String val) {
        boolean isDeleted = false;

        if (val != null && !val.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (items[i] != null && items[i].equals(val)) {
                    for (int j = i; j < index - 1; j++) {
                        items[j] = items[j + 1];
                    }
                    items[index - 1] = null;
                    index--;
                    isDeleted = true;
                    break;
                }
            }
        } else {
            System.out.println("Invalid value");
        }

        if (!isDeleted) System.out.println("Value not found");
        return isDeleted;
    }
}