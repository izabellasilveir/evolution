package com.erp.evolution.beans;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "sku", unique = true)
	private String sku;

	@Column(name = "min_stock")
	private Integer minStock;

	@Column(name = "barcode", unique = true)
	private String barcode;

	@Column(nullable = false, name = "name")
	private String name;

	@Column(name = "cost_price")
	private BigDecimal costPrice;

	@Column(name = "sale_price")
	private BigDecimal salePrice;

	@OneToOne(mappedBy = "product")
	private StockBalance stockBalance;

	@OneToMany(mappedBy = "product")
	private List<StockMovement> stockMovements;

	@OneToMany(mappedBy = "product")
	private List<OrderItem> orderItems;

	@Override
	public int hashCode() {
		return Objects.hash(name, sku);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Product other = (Product) obj;
		return Objects.equals(name, other.name) && Objects.equals(sku, other.sku);
	}

}
