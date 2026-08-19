package com.project.mmdo;

import com.project.mmdo.controllers.TablesWindowController;
import com.project.mmdo.model.*;

import java.util.Arrays;

import static com.project.mmdo.model.Rat.*;

public class GomoriMethod {


    public void gomoriCalculate(Result result, SimplexTable table, int quantityOfDoubleEl, ObjectiveFunction function, TablesWindowController controller) {
        newFunctionValue(table);

        newNumsInBasic(table);
        oldSimplexTableNewColumns(table);

        methodVidsichen(result, table, quantityOfDoubleEl, controller);

        Calculation.calculateIndexes(table);

        controller.gomoriFirstTableToScreen(table);
        do {
            table = getCalculatedSimplexTable(table, controller);
            controller.allGomoriTableToScreen(table);
        } while (firstColWithNegatives(table));


        Result res = Calculation.getResult(table, function.quantityOfInitialVal, function.isEarlierWasMin);

        Calculation.checkInteger(table, res, function, controller);
        controller.resultGomoriToScreen(res, true);

    }

    public static void newFunctionValue(SimplexTable table) {
        FunctionValInTable[] newCoef = Arrays.copyOf(table.functionValues, table.functionValues.length + 1);

        newCoef[newCoef.length - 1] = new FunctionValInTable(new ObjectValue(ZERO, ZERO), newCoef.length);
        newCoef[newCoef.length - 1].valNum = newCoef.length;

        table.functionValues = newCoef;
        System.out.println(table);

    }

    private boolean firstColWithNegatives(SimplexTable table) {

        for (int i = 0; i < table.getRows(); i++) {
            if (table.get(i, 0).lessThan(ZERO)) {
                return true;
            }
        }
        return false;
    }

    public static SimplexTable getCalculatedSimplexTable(SimplexTable table, TablesWindowController controller) {
        int minRow = getMinRow(table);
        int minCol = getMinCol(table, minRow);

        controller.elementGomoriToScreen(minRow, minCol, table);

        Calculation.changeInBasis(table, minRow, minCol);
        SimplexTableRow[] newMainTable = Calculation.multiplyTable(table, minRow, minCol);
        table = new SimplexTable(table.numThatInBasis, newMainTable, table.functionValues);
        Calculation.calculateIndexes(table);
        return table;
    }

    public static void methodVidsichen(Result result, SimplexTable table, int quantityOfDoubleEl, TablesWindowController controller) {

        Rat[] vidsichenia = new Rat[table.getColumns()];
        for (int i = 0; i < vidsichenia.length; i++) {
            vidsichenia[i] = ZERO;
        }

        double doubleRes = 0;
        int indexOfDoubleRes = 0;

        if (quantityOfDoubleEl != 1) {
            for (int i = 0; i < result.resultsOfX.length; i++) {

                double fractionalPart = Rat.getFractional(result.resultsOfX[i]);

                if (fractionalPart != 0 && (fractionalPart > doubleRes)) {
                    doubleRes = fractionalPart;
                    indexOfDoubleRes = i;
                }
            }
        } else {
            for (int i = 0; i < result.resultsOfX.length; i++) {
                //якщо число дробове
                if (!result.resultsOfX[i].isInteger()) {
                    doubleRes = Rat.getFractional(result.resultsOfX[i]);
                    indexOfDoubleRes = i;

                }
            }
        }

        for (int j = 0; j < table.getColumns(); j++) {

            Rat doubleEl = table.get(table.getRowIndexByX(indexOfDoubleRes + 1), j);
            //1
            if (!doubleEl.isInteger() && doubleEl.greaterThan(ZERO)) {

                vidsichenia[j] = (doubleEl.sub(Rat.wholePart(doubleEl))).mul(MINUS_ONE);
            }
            //2
            else if (!doubleEl.isInteger() && doubleEl.lessEqualsThan(ONE)) {

                if (Rat.wholePart(doubleEl).getNum() * (-1) > 0) {
                    vidsichenia[j] = ((doubleEl.add(Rat.wholePart(doubleEl)))).mul(MINUS_ONE);

                } else if (Rat.wholePart(doubleEl).getNum() * (-1) < 1) {
                    vidsichenia[j] = doubleEl.add(ONE).mul(MINUS_ONE);

                }
            }

        }

        vidsichenia[vidsichenia.length - 1] = ONE;

        if (controller != null){
            controller.vidsichenyaToScreen(vidsichenia);
        }

        //add row to simplex table
        table.addTableRow(new SimplexTableRow(table.getColumns() - 1, vidsichenia));
    }

    public static void oldSimplexTableNewColumns(SimplexTable table) {
        int col = table.getColumns();
        //simplex table columns
        for (int i = 0; i < table.getRows(); i++) {
            table.mainTable[i].row = Arrays.copyOf(table.mainTable[i].row, col + 1);
            table.mainTable[i].row[table.getColumns() - 1] = ZERO;
        }

    }

    public static void newNumsInBasic(SimplexTable table) {
        //new num in basic
        table.numThatInBasis = Arrays.copyOf(table.numThatInBasis, table.numThatInBasis.length + 1);
        for (int i = table.numThatInBasis.length - 1; i < table.numThatInBasis.length; i++) {
            table.numThatInBasis[i] = new ObjectValue(ZERO, ZERO);
        }
    }


    public static int getMinCol(SimplexTable table, int minRow) {
        Rat minVal = new Rat(Integer.MAX_VALUE);
        int minCol = 0;
        for (int i = 1; i < table.getColumns(); i++) {

            boolean res = table.get(minRow, i).lessThan(ZERO) && !table.indexes[i].numAfter.equalsTo(ZERO);

            if ((res) && (table.indexes[i].numAfter.div(table.get(minRow, i).mul(MINUS_ONE))).lessThan(minVal)) {
                minCol = i;
                minVal = table.indexes[i].numAfter.div(table.get(minRow, i).mul(MINUS_ONE));
            }
        }
        return minCol;
    }

    public static int getMinRow(SimplexTable table) {
        int minRow = 0;
        Rat minVal = null;/*new Rat();*/
        for (int i = 0; i < table.getRows(); i++) {
            if (minVal == null || (table.get(i, 0).lessThan(ZERO) && table.get(i, 0).lessThan(minVal))) {
                minRow = i;
                minVal = table.get(i, 0);
            }
        }
        return minRow;
    }
}
