import model.entities.InfoPeople;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Locale.setDefault(new Locale("en", "US"));
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter full file path: ");
    String path = sc.next();
    System.out.print("Enter salary: ");
    String salary = sc.next();

    try(BufferedReader br = new BufferedReader(new FileReader(path));){

        String line = br.readLine();

        List<InfoPeople> list = new ArrayList<>();

        while(line != null){
            String[] field =  line.split(",");
            list.add(new InfoPeople(field[0], field[1], Double.parseDouble(field[2])));
            line = br.readLine();
        }
        Comparator<String> comp = (s1,s2) -> s1.toUpperCase().compareTo(s2.toUpperCase());

        List<String> name = list.stream()
                .filter(x -> x.getSalary() >= Double.parseDouble(salary))
                .map(x -> x.getEmail())
                .sorted(comp)
                        .collect(Collectors.toList());
        
        System.out.println("Email of people whose salary is more than 2000.00: ");
        for(String s : name){
            System.out.println(s);
        }

        double sumOfSalaryM = list.stream()
                .filter(x -> x.getName().charAt(0) == 'M' )
                .map (x-> x.getSalary())
                .reduce(0.0, (sa1, sa2) -> sa1 + sa2);

        System.out.print("Sum of salary of people whose name starts with 'M': ");
        System.out.println(sumOfSalaryM);





    } catch (FileNotFoundException e) {
        throw new RuntimeException(e);
    } catch (IOException e) {
        throw new RuntimeException(e);
    }


    sc.close();
}
