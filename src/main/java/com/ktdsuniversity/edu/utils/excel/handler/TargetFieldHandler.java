package com.ktdsuniversity.edu.utils.excel.handler;

import com.ktdsuniversity.edu.utils.excel.annotation.ExcelColumn;

import java.lang.reflect.Field;
import java.util.List;

public class TargetFieldHandler {

        private final List<Field> fieldPath;
        private final ExcelColumn annotation;

        public TargetFieldHandler(List<Field> fieldPath, ExcelColumn annotation) {
            this.fieldPath = fieldPath;
            this.annotation = annotation;
        }

        public String getHeaderName() {
            return this.annotation.headerName();
        }

        public int getOrder() {
            return this.annotation.order();
        }

        public Object getValue(Object rootData) throws IllegalAccessException {
            Object current = rootData;

            for (Field field : fieldPath) {
                if (current == null) {
                    return null;
                }
                field.setAccessible(true);
                current = field.get(current);
            }

            return current;
        }
    }

