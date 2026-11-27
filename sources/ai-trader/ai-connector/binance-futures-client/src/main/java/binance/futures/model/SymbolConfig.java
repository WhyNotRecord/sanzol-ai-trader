package binance.futures.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SymbolConfig {
	private String symbol;
	private String marginType;
	private Boolean isAutoAddMargin;
	private Integer leverage;
	private String maxNotionalValue;

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getMarginType() {
		return marginType;
	}

	public void setMarginType(String marginType) {
		this.marginType = marginType;
	}

	public Boolean getIsAutoAddMargin() {
		return isAutoAddMargin;
	}

	public void setIsAutoAddMargin(Boolean isAutoAddMargin) {
		this.isAutoAddMargin = isAutoAddMargin;
	}

	public Integer getLeverage() {
		return leverage;
	}

	public void setLeverage(Integer leverage) {
		this.leverage = leverage;
	}

	public String getMaxNotionalValue() {
		return maxNotionalValue;
	}

	public void setMaxNotionalValue(String maxNotionalValue) {
		this.maxNotionalValue = maxNotionalValue;
	}
}
