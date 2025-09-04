
package tvapp;

import java.util.*;

public class Series {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<TVApp> seriesList = new ArrayList<>();

    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("*********************");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age = "";
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            try {
                int ageInt = Integer.parseInt(age);
                if (ageInt >= 2 && ageInt <= 18) {
                    break;
                } else {
                    System.out.println("You have entered an incorrect series age!!!");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an incorrect series age!!!");
            }
            System.out.print("Please re-enter the series age >> ");
        }

        System.out.print("Enter the number of episodes for " + name + ": ");
        String episodes = scanner.nextLine();

        seriesList.add(new TVApp(id, name, age, episodes));
        System.out.println("Series processed successfully!!!\n");
    }

    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();
        boolean found = false;

        for (TVApp series : seriesList) {
            if (series.seriesId.equals(id)) {
                System.out.println(series);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
    }

    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();

        for (TVApp series : seriesList) {
            if (series.seriesId.equals(id)) {
                System.out.print("Enter the series name: ");
                series.seriesName = scanner.nextLine();

                String age = "";
                while (true) {
                    System.out.print("Enter the age restriction: ");
                    age = scanner.nextLine();
                    try {
                        int ageInt = Integer.parseInt(age);
                        if (ageInt >= 2 && ageInt <= 18) {
                            break;
                        } else {
                            System.out.println("You have entered an incorrect series age!!!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("You have entered an incorrect series age!!!");
                    }
                    System.out.print("Please re-enter the series age >> ");
                }
                series.seriesAge = age;

                System.out.print("Enter the number of episodes: ");
                series.seriesNumberOfEpisodes = scanner.nextLine();

                System.out.println("Series updated successfully!\n");
                return;
            }
        }

        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();

        Iterator<TVApp> iterator = seriesList.iterator();
        while (iterator.hasNext()) {
            TVApp series = iterator.next();
            if (series.seriesId.equals(id)) {
                System.out.print("Are you sure you want to delete series " + id + " from the system? (Yes = y): ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("y")) {
                    iterator.remove();
                    System.out.println("Series with Series Id: " + id + " WAS deleted!");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                return;
            }
        }

        System.out.println("Series with Series Id: " + id + " was not found!");
    }

    public void SeriesReport() {
        int count = 1;
        for (TVApp series : seriesList) {
            System.out.println("Series " + count++);
            System.out.println("------------------------------");
            System.out.println(series);
        }
        if (seriesList.isEmpty()) {
            System.out.println("No series data available.");
        }
    }

    public void ExitSeriesApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }
}
