package com.example.bt_thuvien

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.CheckBox
import android.widget.TextView

class SachAdapter(
    private val context: Context,
    private val data: List<String>
) : BaseAdapter() {

    // Trả về số lượng item trong danh sách
    override fun getCount(): Int = data.size

    // Lấy đối tượng tại vị trí position
    override fun getItem(position: Int): Any = data[position]

    // Trả về id cho item
    override fun getItemId(position: Int): Long = position.toLong()

    // Hàm tạo View cho từng dòng của ListView
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        // Tái sử dụng View nếu có, nếu không thì inflate layout item_sach.xml
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_sach, parent, false)

        // Tìm các view trong item
        val chkSach = view.findViewById<CheckBox>(R.id.chkSach)
        val tvTenSach = view.findViewById<TextView>(R.id.tvTenSach)

        // Gán dữ liệu
        tvTenSach.text = data[position]
        chkSach.isChecked = true

        return view
    }
}
