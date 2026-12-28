package com.example.listsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import java.util.List;

public class ProductAdapter extends ArrayAdapter<Product> {

    private final LayoutInflater inflater;
    private final List<Product> products;

    public ProductAdapter(Context context, List<Product> products) {
        super(context, 0, products);
        this.products = products;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_product, parent, false);
            holder = new ViewHolder();
            holder.name = convertView.findViewById(R.id.productName);
            holder.quantity = convertView.findViewById(R.id.productQuantity);
            holder.btnMinus = convertView.findViewById(R.id.btnMinus);
            holder.btnPlus = convertView.findViewById(R.id.btnPlus);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Product product = products.get(position);

        holder.name.setText(product.getName());
        holder.quantity.setText(product.getQuantity() + " " + product.getUnit());

        // Обработчики кнопок увеличивают / уменьшают количество продукта
        holder.btnPlus.setOnClickListener(v -> {
            product.setQuantity(product.getQuantity() + 1);
            holder.quantity.setText(product.getQuantity() + " " + product.getUnit());
        });

        holder.btnMinus.setOnClickListener(v -> {
            if (product.getQuantity() > 0) {
                product.setQuantity(product.getQuantity() - 1);
                holder.quantity.setText(product.getQuantity() + " " + product.getUnit());
            }
        });

        return convertView;
    }

    static class ViewHolder {
        TextView name;
        TextView quantity;
        Button btnMinus;
        Button btnPlus;
    }
}
