package dev.flondy.tatings;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;





public class MainActivity extends Activity
{
	
	 /** The view to show the ad. */
    private AdView adView ;

    /* Your ad unit id. Replace with your actual ad unit id. */
    private static final String AD_UNIT_ID = "ca-app-pub-5414395840028991/6854955267" ;

  
    
  
  
    /** Called when the activity is first created. */
    @Override
    public void onCreate(Bundle savedInstanceState)
	{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
    }
	

    
    
    
    
    
    
    

 // FLONDY SCREEN und lizenzscreen
 	
 	public void gototw (View view) {
 		goToUrl ( "https://twitter.com/Flondy_Dev");
 	}

 	public void gotofb (View view) {
 		goToUrl ( "https://m.facebook.com/profile.php?id=703595876370289");
 	}

 	public void fd (View view) {
 		goToUrl ( "http://flondy.com");
 	}

 	public void gotogplay (View view) {
         goToUrl ( "http://flondy.com");
     }

 	public void gotoflondystore (View view) {
         goToUrl ( "http://flondy.com");
     }
 	
 	
 	public void gotoemailusgmail (View view) {
 		
 		Intent sendIntent;

 		sendIntent = new Intent(Intent.ACTION_SEND);
 		sendIntent.putExtra(Intent.EXTRA_EMAIL  , new String[]{"flondy.dev@gmail.com"});
 		sendIntent.putExtra(Intent.EXTRA_SUBJECT, "Hello Flondy it´s about:");
 		sendIntent.putExtra(Intent.EXTRA_TEXT, "Hello Flondy it´s about: ");
 		sendIntent.putExtra(Intent.EXTRA_STREAM, Uri.parse("file://" + ""));
 		sendIntent.setType("image/jpeg");

 		startActivity(Intent.createChooser(sendIntent, "Send Mail"));
 		}
 	
 	
 	
 	public void gotoemailusflondymail (View view) {Intent sendIntent;

 	sendIntent = new Intent(Intent.ACTION_SEND);
 	sendIntent.putExtra(Intent.EXTRA_EMAIL  , new String[]{"contact@flondy.com"});
 	sendIntent.putExtra(Intent.EXTRA_SUBJECT, "Hello Flondy it´s about:");
 	sendIntent.putExtra(Intent.EXTRA_TEXT, "Hello Flondy it´s about: ");
 	sendIntent.putExtra(Intent.EXTRA_STREAM, Uri.parse("file://" + ""));
 	sendIntent.setType("image/jpeg");

 	startActivity(Intent.createChooser(sendIntent, "Send Mail"));
 	}
 	
 	
 	
 	
   private void goToUrl (String url) {
 	  Uri uriUrl = Uri.parse(url);
 	  Intent launchBrowser = new Intent(Intent.ACTION_VIEW, uriUrl);
 	  startActivity(launchBrowser);
 	}
 	
   
   
   
	public void showklick (View view) {
	}
	
	public void dev (View view) {
	setContentView(R.layout.flondy);
	
		ScrollView devscroll = (ScrollView) findViewById(R.id.flondyscrollview);
		getLayoutInflater().inflate(R.layout.flondycontent, devscroll);
		
	}
	
	public void more (View view) {
	setContentView(R.layout.morescreen);
	}
	
	public void lizenz (View view) {
	setContentView(R.layout.lizenzscreen);
	

	ScrollView lizscroll = (ScrollView) findViewById(R.id.lizenzscrollview);
	getLayoutInflater().inflate(R.layout.lizenzcontent, lizscroll);
	
	}
	
	
	//flondyend
	
	
	
	
	public void upload (View view) {
	setContentView(R.layout.hochladen);
	
		ScrollView hochladescroll = (ScrollView) findViewById(R.id.hochladenscrollview);
		getLayoutInflater().inflate(R.layout.hochladencontent, hochladescroll);
	
	}
	
	
	public void hochladen (View view) {
		
		Intent sendIntent;

		sendIntent = new Intent(Intent.ACTION_SEND);
		sendIntent.putExtra(Intent.EXTRA_EMAIL  , new String[]{"contact@flondy.com"});
		sendIntent.putExtra(Intent.EXTRA_SUBJECT, "Upload this Photo/s to Tatings pls :)");
		sendIntent.putExtra(Intent.EXTRA_TEXT, "Hello Flondy i want to upload my Photo/s to your Application and make it public, to show the others how beautiful it look. The Picture is appended to this email.");
		sendIntent.putExtra(Intent.EXTRA_STREAM, Uri.parse("file://" + ""));
		sendIntent.setType("image/jpeg");

		startActivity(Intent.createChooser(sendIntent, "Send Mail"));
	}
	
	public void back (View view) {
	setContentView(R.layout.main); }
	
	
	
	
	public void notyet (View view) {

		Toast.makeText(MainActivity.this, 
					   "Tut uns leid ðŸ˜¢ diese Funktion ist noch nicht verfügbar.", Toast.LENGTH_LONG).show();
	}
	
	
	
	public void nothere (View view) {

		Toast.makeText(MainActivity.this, 
					   "Unterstüzt uns ðŸ’œ in dem ihr uns eure Bilder schickt, oder unsere Apps weiter verbreitet.", Toast.LENGTH_LONG).show();
	}
	
	
	
	public void donothing (View view) {
	}
	
	
	public void switchtotattoos (View view) {
	
	setContentView(R.layout.tattooscreen);
	
		ScrollView tattoosscroll = (ScrollView) findViewById(R.id.tattoosscrollview);
		getLayoutInflater().inflate(R.layout.tattoocontent, tattoosscroll);
		
		ScrollView adsscroll = (ScrollView) findViewById(R.id.adscrollview);
		getLayoutInflater().inflate(R.layout.adcontent, adsscroll);
		
		
	
		  
	    // Create an ad.
	    adView = new AdView(this );
	    adView.setAdSize(AdSize.SMART_BANNER);
	    adView.setAdUnitId( AD_UNIT_ID);

	    // Add the AdView to the view hierarchy. The view will have no size
	    // until the ad is loaded.
	    LinearLayout layout = (LinearLayout) findViewById(R.id. adsviewing);
	    layout.addView( adView);
	    


	    // Create an ad request. Check logcat output for the hashed device ID to
	    // get test ads on a physical device.
	    AdRequest adRequest = new AdRequest.Builder()
	        .addTestDevice(AdRequest. DEVICE_ID_EMULATOR)
	        .addTestDevice( "INSERT_YOUR_HASHED_DEVICE_ID_HERE" )
	        .build();

	    // Start loading the ad in the background.
	    adView.loadAd(adRequest);
	  }




	  @Override
	  public void onResume() {
	    super.onResume();
	    if (adView != null) {
	      adView.resume();
	    }
	  }


	  @Override
	  public void onPause() {
	    if (adView != null) {
	      adView.pause();
	    }
	    super.onPause();
	  }

	  /** Called before the activity is destroyed. */


	  @Override
	  public void onDestroy() {
	    // Destroy the AdView.
	    if (adView != null) {
	      adView.destroy();
	    }
	    super.onDestroy();
	  }

	  
	  
	  
     


        
        
       

	
	
	
	
	public void switchtopiercings (View view) {

	setContentView(R.layout.piercingscreen);
     
	    ScrollView piercingsscroll = (ScrollView) findViewById(R.id.piercingsscrollview);
		getLayoutInflater().inflate(R.layout.piercingcontent, piercingsscroll);
	
		ScrollView adsscroll2 = (ScrollView) findViewById(R.id.adscrollview2);
		getLayoutInflater().inflate(R.layout.adcontent2, adsscroll2);
	
		  
	    // Create an ad.
	    adView = new AdView(this );
	    adView.setAdSize(AdSize.SMART_BANNER);
	    adView.setAdUnitId( AD_UNIT_ID);

	    // Add the AdView to the view hierarchy. The view will have no size
	    // until the ad is loaded.
	    LinearLayout layout = (LinearLayout) findViewById(R.id. adsviewing2);
	    layout.addView( adView);
	    


	    // Create an ad request. Check logcat output for the hashed device ID to
	    // get test ads on a physical device.
	    AdRequest adRequest = new AdRequest.Builder()
	        .addTestDevice(AdRequest. DEVICE_ID_EMULATOR)
	        .addTestDevice( "INSERT_YOUR_HASHED_DEVICE_ID_HERE" )
	        .build();

	    // Start loading the ad in the background.
	    adView.loadAd(adRequest);
	  }




	  public void onResumee() {
	    super.onResume();
	    if (adView != null) {
	      adView.resume();
	    }
	  }


	  public void onPausee() {
	    if (adView != null) {
	      adView.pause();
	    }
	    super.onPause();
	  }

	  /** Called before the activity is destroyed. */


	  public void onDestroyy() {
	    // Destroy the AdView.
	    if (adView != null) {
	      adView.destroy();
	    }
	    super.onDestroy();
	  }

      


	
	
	
	
	
	

	
}
