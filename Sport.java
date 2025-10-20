package ro.tema.sport.pojo;

public class Sport{
	
	private int id;
	private String model;
	private String marime;
	private String culoare;
	
	public Sport(int id, String model, String marime, String culoare) {
		super();
		this.id = id;
		this.model = model;
		this.marime = marime;
		this.culoare = culoare;
	}
	public Sport(String model, String marime, String culoare) {
		super();
		this.model = model;
		this.marime = marime;
		this.culoare = culoare;
	}
	
	public Sport() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getMarime() {
		return marime;
	}
	public void setMarime(String marime) {
		this.marime = marime;
	}
	public String getCuloare() {
		return culoare;
	}
	public void setCuloare(String culoare) {
		this.culoare = culoare;
	}
	
	
}