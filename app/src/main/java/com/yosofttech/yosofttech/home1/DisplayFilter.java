package com.yosofttech.yosofttech.home1;

import com.yosofttech.yosofttech.business.CatalogueModel;

import java.util.Comparator;

public class DisplayFilter implements Comparator<CatalogueModel>
    {
        public int compare(CatalogueModel o1, CatalogueModel o2)
        {
            return  Float.compare(o1.getDisplaySeq(),o2.getDisplaySeq());
        }
    }

