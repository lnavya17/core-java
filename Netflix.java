class Netflix {
    private String seriesNames[] = new String[19];
    int index;

    public boolean addSeries(String seriesName) {
        boolean isSeriesAdded = false;

        if (seriesName != null && !seriesName.isEmpty()) {
            seriesNames[index] = seriesName;
            index++;
            isSeriesAdded = true;
        } else {
            System.out.println("Enter valid series name");
        }

        return isSeriesAdded;
    }

    public void getSeries() {
        for (String seriesName : seriesNames) {
			if(seriesName!=null){
				System.out.println(seriesName);
			}
        }
    }

    public String getWebSeriesByIndex(int index) {
        String seriesName = null;

        if (index < seriesNames.length) {
            seriesName = seriesNames[index];
        } else {
            System.out.println("Invalid index: " + index);
        }

        return seriesName;
    }

    // Method in SAME STYLE as your AppManager
    public int getIndexByWebSeries(String webSeries) {
        int indexValue = 0;

        for (String seriesName : seriesNames) {
            if (webSeries != null && !webSeries.isEmpty()) {
                if (webSeries != seriesName) {
                    indexValue++;
                } else {
                    break;
                }
            } else {
                System.out.println("Invalid series name:" + webSeries);
            }
        }

        return indexValue;
    }

    public boolean updateSeriesName(String existingSeries, String updatedSeries) {
        boolean isUpdated = false;

        for (int i = 0; i < seriesNames.length; i++) {
            if (updatedSeries != null && !updatedSeries.isEmpty()) {
                if (seriesNames[i] == existingSeries) {
                    seriesNames[i] = updatedSeries;
                    isUpdated = true;
                }
            } else {
                System.out.println("Enter valid updating series name");
            }
        }

        if (!isUpdated) {
            System.out.println("Series not found in array");
        }

        return isUpdated;
    }

    public boolean deleteSeries(String seriesToDelete) {
        boolean isDeleted = false;

        if (seriesToDelete != null && !seriesToDelete.isEmpty()) {
            for (int i = 0; i < index; i++) {
                if (seriesNames[i] != null && seriesNames[i].equals(seriesToDelete)) {

                    for (int j = i; j < index - 1; j++) {
                        seriesNames[j] = seriesNames[j + 1];
                    }

                    seriesNames[index - 1] = null;
                    index--;

                    isDeleted = true;
                    break;
                }
            }

            if (!isDeleted) {
                System.out.println("Series not found: " + seriesToDelete);
            }

        } else {
            System.out.println("Invalid series name: " + seriesToDelete);
        }

        return isDeleted;
    }
}