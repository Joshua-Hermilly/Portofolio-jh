import java.util.List;
import java.util.ArrayList;

import java.util.Scanner;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;

import iut.algo.Decomposeur;


/*---------------------------------*/
/*  Class Valderia                 */
/*---------------------------------*/
public class Valderia 
{
	/*-------------------------------*/
	/* Attributs                     */
	/*-------------------------------*/
	private List<Territoire> lstTerritoires;
	private List<Province>   lstProvinces;

	/*-------------------------------*/
	/* Constructeur                  */
	/*-------------------------------*/
	public Valderia ()
	{
		this.lstTerritoires = new ArrayList<Territoire>();
		this.lstProvinces   = new ArrayList<Province>();

		this.initProvince();
		this.initTerritoire();
	}

	/*-------------------------------*/
	/* Accesseurs                    */
	/*-------------------------------*/
	public Province getProvince ( String codeProvince )
	{	
		for ( Province province : this.lstProvinces )
		{
			if ( province.getCodeProvince().equals( codeProvince ))
			{

				return province;
			}
		}

		return null;
	}


	public List<Territoire> getCopieTerritoires ()
	{
		List<Territoire> listCopieTerritoires = new ArrayList<Territoire>();

		if ( this.lstTerritoires != null && !this.lstTerritoires.isEmpty() )
		{
			listCopieTerritoires.addAll( this.lstTerritoires );
		}
		
		return listCopieTerritoires;
	}

	public List<Province> getCopieProvinces ()
	{
		List<Province> listCopieProvinces = new ArrayList<Province>();
		
		for ( int cptP=0; cptP<this.lstProvinces.size(); cptP++)
		{
			listCopieProvinces.add( this.lstProvinces.get( cptP ) );
		}

		return listCopieProvinces;
	}

	public void genererHtml ()
	{
		try
		{
			PrintWriter pw = new PrintWriter( new FileOutputStream("index.html") );

			pw.println("<html>");
			for ( Province province : this.lstProvinces )
			{
				pw.println("<arcitcle><h1>" + province.getNomProvince() + "</h1>");
				pw.println("<img src=./html/images/"+province.getNomProvince() +".png>" );
				pw.println("<p>" + province.getNbTerritoire() +"territroires " );
			}

			pw.close();
		}
		catch (Exception e){ e.printStackTrace(); }
	}

	
	/*-------------------------------*/
	/* Modificateurs                 */
	/*-------------------------------*/
	private void initProvince()
	{
		Decomposeur dec;
		String      enreg;
		
		String codeProvince = "";
		String nomProvince  = "";
		int    cptL         =  0;

		try
		{
			Scanner scDept = new Scanner (  new FileInputStream ( "./data/liste_province.data" ), "UTF8"  );

			while ( scDept.hasNextLine() )
			{
				enreg = scDept.nextLine();
				dec   = new Decomposeur ( enreg );

				if ( cptL != 0 )
				{
					codeProvince = dec.getString(0);
					nomProvince  = dec.getString(1);

					this.lstProvinces.add ( new Province(codeProvince, nomProvince) );
				}

				cptL++;
			}

		}
		catch(Exception e){ e.printStackTrace(); }
	}


	private void initTerritoire()
	{
		Decomposeur dec;
		String      enreg;
		
		Province   province   = null;
		Territoire territoire = null;

		//code_territoire	nom	population	superficie	code_province
		int    codeTerritoire = 0;
		String nomTerritoire  = "";
		int    population     = 0;
		int    superficie     = 0;
		String codeProvince   = "";
		
		int    cptL         =  0;
		try
		{
			Scanner scDept = new Scanner (  new FileInputStream ( "./data/liste_territoire.data" ), "UTF8"  );

			while ( scDept.hasNextLine() )
			{
				enreg = scDept.nextLine();
				dec   = new Decomposeur ( enreg );

				if ( cptL != 0 )
				{
					codeTerritoire = dec.getInt   ( 0 );
					nomTerritoire  = dec.getString( 1 );
					population     = dec.getInt   ( 2 );
					superficie     = dec.getInt   ( 3 );
					codeProvince   = dec.getString( 4 );
				
					province   = this.getProvince( codeProvince );
					if ( province != null )
					{
						territoire = new Territoire( codeTerritoire, 
						                             nomTerritoire, 
						                             population, 
						                             superficie, 
						                             province); 

						this.lstTerritoires.add ( territoire );
					}
				}

				cptL++;
			}

		}
		catch(Exception e){ e.printStackTrace(); }
	}
	
}
