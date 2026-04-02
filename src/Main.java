//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) {
    File folder = new File("C:\\temp\\out");
    folder.mkdirs(); // cria tudo se não existir

    Scanner sc = new Scanner(System.in);

    String path = folder + "\\summary.csv";

    List<Produtos>lista = new ArrayList<>();
    lista.add(new Produtos("TV LED",1290.99,1));
    lista.add(new Produtos("Video Game chair",350.50,2));
    lista.add(new Produtos("Iphone X",900.00,2));
    lista.add(new Produtos("Sansung Galaxy",850.00,2));
   ;
    try( BufferedWriter bw = new BufferedWriter(new FileWriter(path))){
        for (Produtos prod : lista){
            bw.write(prod.toString());
            bw.newLine();

        }
    }
    catch (IOException e){
        e.printStackTrace();
    }




}
