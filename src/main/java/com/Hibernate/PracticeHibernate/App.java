package com.Hibernate.PracticeHibernate;

import com.Hibernate.PracticeHibernate.Repository.LogicalCrud;

public class App 
{
    public static void main( String[] args )
    {
        LogicalCrud lc = new LogicalCrud();
        lc.printData();
        
    }
}
