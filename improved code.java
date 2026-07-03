try (BufferedReader reader =
        new BufferedReader(new FileReader("data.txt"))) {

    String line = reader.readLine();
    System.out.println(line);

} catch (IOException e) {
    e.printStackTrace();
}