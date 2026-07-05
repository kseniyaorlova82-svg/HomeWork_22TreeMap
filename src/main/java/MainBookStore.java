import java.io.*;
import java.util.TreeMap;

public class MainBookStore {
    public static void main(String[] args) {
   String home = System.getProperty("user.home");
  TreeMap<Book, Integer> bookStore = new TreeMap<>();

  String folderPath = home + File.separator + "bookStore";
  String fileName = "books.txt";

 readBooksFromFile(bookStore, folderPath, fileName);
 printBooksStore(bookStore);
  fillBooksMap(bookStore);
 printBooksStore(bookStore);
  saveBooksToFile(bookStore, folderPath, fileName);
    }

 private static void readBooksFromFile(TreeMap<Book, Integer> bookStore,
                                          String folderPath,
                                          String fileName) {
 String filePath = folderPath + File.separator + fileName;
 File fl = new File(filePath);

  if (fl.exists() == false) {
     System.out.println("file " + filePath + " not exists");
            return;
        }

        try {
 FileReader fr = new FileReader(fl);
  BufferedReader br = new BufferedReader(fr);

   while (true) {
    String fromFile = br.readLine();

     if (fromFile == null) {
          br.close();
           break;
                }

// "War and Peace#Tolstoy#1225#25.5#3"
    String[] ar = fromFile.split("#");

  String title = ar[0];
  String author = ar[1];
  int pages = Integer.parseInt(ar[2]);
   double price = Double.parseDouble(ar[3]);
  int quantity = Integer.parseInt(ar[4]);

    Book book = new Book(title, author, pages, price);
   bookStore.put(book, quantity);
            }

      } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

  private static void saveBooksToFile(TreeMap<Book, Integer> bookStore,
      String folderPath,
       String fileName) {
  File folder = new File(folderPath);

if (folder.exists() == false)
      folder.mkdirs();

 String filePath = folderPath + File.separator + fileName;

File fl = new File(filePath);
 if (fl.exists() == false) {
  try {
     fl.createNewFile();
    } catch (IOException e) {
     System.out.println(e.getMessage());
            }
        }

  try {
     FileWriter fw = new FileWriter(fl);
     BufferedWriter bw = new BufferedWriter(fw);
 for (Book b : bookStore.keySet()) {
  String toFile = b.getTitle()
                        + "#" + b.getAuthor() + "#"
                        + b.getPages() + "#"
                        + b.getPrice() + "#"
                        + bookStore.get(b);

    bw.write(toFile);
    bw.newLine();
            }

    bw.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printBooksStore(TreeMap<Book, Integer> bookStore) {
        for (Book b : bookStore.keySet()) {
            System.out.println(b + ", quantity=" + bookStore.get(b));
        }
        System.out.println("********************************");
    }

    private static void fillBooksMap(TreeMap<Book, Integer> bookStore) {
   InputStreamReader isr = new InputStreamReader(System.in);
   BufferedReader br = new BufferedReader(isr);

 while (true) {
    try {
    System.out.print("Enter title >>>");
   String title = br.readLine();

  System.out.print("Enter author >>>");
   String author = br.readLine();

   System.out.print("Enter pages >>>");
    String answer = br.readLine();
     int pages = Integer.parseInt(answer);

    System.out.print("Enter price >>>");
    answer = br.readLine();
   double price = Double.parseDouble(answer);

      System.out.print("Enter quantity >>>");
      answer = br.readLine();
      int quantity = Integer.parseInt(answer);

      Book book = new Book(title, author, pages, price);
       bookStore.put(book, quantity);

       System.out.print("Another one? yes/no  >>>>");
       answer = br.readLine();

      if (answer.equalsIgnoreCase("no")) {
        br.close();
         break;
        }

    } catch (IOException e) {
 System.out.println(e.getMessage());
     }
  }
  }
}
