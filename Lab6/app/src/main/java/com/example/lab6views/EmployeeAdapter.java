package com.example.lab6views;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.EmployeeViewHolder> {

    private final List<Employee> employeeList;

    public EmployeeAdapter(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    @NonNull
    @Override
    public EmployeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_employee, parent, false);
        return new EmployeeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EmployeeViewHolder holder, int position) {
        Employee emp = employeeList.get(position);
        holder.tvId.setText("ID: " + emp.getId());
        holder.tvName.setText(emp.getName());
        holder.tvAddress.setText("Address: " + emp.getAddress());
        holder.tvSalary.setText(String.format(Locale.getDefault(), "Salary: Rs. %,.2f", emp.getSalary()));
    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }

    static class EmployeeViewHolder extends RecyclerView.ViewHolder {
        TextView tvId, tvName, tvAddress, tvSalary;

        public EmployeeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvId = itemView.findViewById(R.id.tvEmpId);
            tvName = itemView.findViewById(R.id.tvEmpName);
            tvAddress = itemView.findViewById(R.id.tvEmpAddress);
            tvSalary = itemView.findViewById(R.id.tvEmpSalary);
        }
    }
}
