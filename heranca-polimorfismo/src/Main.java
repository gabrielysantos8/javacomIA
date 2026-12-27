public class Main {

    public static void main(String[] args){

        // Employee employee = new Employee(); // classe abstrata não pode ser estanciada
        // Manager manager = new Manager();

        Employee manager = new Manager();
        printEmployee(new Manager());
        printEmployee(new Salesman());
    }

    public static void printEmployee(Employee employee){

        System.out.printf("-----%s-----\n" , employee.getClass().getCanonicalName());
        /* if (employee instanceof Manager manager) {

            employee.setName("João");
            manager.setLogin("joão");
            manager.setPassword("123456");

            System.out.println(employee.getName());
            System.out.println(manager.getLogin());
            System.out.println(manager.getPassword());
        } */

        switch (employee){
            case Manager manager -> {
                manager.setCode("321");
                manager.setName("João");
                manager.setSalary(5000);
                manager.setLogin("joão");
                manager.setPassword("123456");
                manager.setCommission(1200);


                System.out.println(manager.getCode());
                System.out.println(manager.getName());
                System.out.println(manager.getSalary());
                System.out.println(manager.getLogin());
                System.out.println(manager.getPassword());
                System.out.println(manager.getCommission());
            }

            case Salesman salesman -> {
                salesman.setCode("654");
                salesman.setName("Lucas");
                salesman.setSalary(2800);
                salesman.setPercentPerSold(10);
                salesman.setSoldAmount(1000);

                System.out.println(salesman.getCode());
                System.out.println(salesman.getName());
                System.out.println(salesman.getSalary());
                System.out.println(salesman.getPercentPerSold());
                System.out.println(salesman.getSoldAmount());
            }
        } // nesse caso que estamos verificando a instância de um objeto, o switch permite trabaçhar sem o default pq a classe é sealed
        System.out.println(employee.getFullSalary(500));
        System.out.println(employee.getFullSalary());


    }

}