class Camera{
	static int resolution;
	static int brandName;
	static String aperture;
	static String shutterSpeed;
	static int iso;
	static int focalLength;
	static int zoom;
	static String stabilization;
	static String frameRate;
	static String whiteBalance;
	
	public static boolean createCamera(int resol, int brand,String apert, String shutSpeed, int isoNumber, int fLength, int focus, String stabilize, String frRate, String whBalance){
		boolean isCameraCreate = false;
		boolean isResolutionVaild = false;
		boolean isBrandValid = false;
		boolean isApertureValid = false;
		boolean isShutterSpeedValid = false;
		boolean isIsoValid = false;
		boolean isFocalLengthValid = false;
		boolean isZoomValid = false;
		boolean isStabilizationValid = false;
		boolean isFrameRateValid = false;
		boolean isWhiteBalanceValid = false;
		
		if( resol != 0 ){
			resolution=resol ;
			System.out.println("resolution is valid");
			isResolutionVaild=true;
		}else{
			System.out.println("resolution is not valid");
		}
		
		if( brand != 0 ){
			brandName= brand;
			System.out.println("Brand name is valid");
			isBrandValid=true;
		}else{
			System.out.println("Brand Name is not valid");
		}
		
		if( apert != null && !apert.isEmpty()){
			aperture= apert;
			System.out.println("Aperture is valid");
			isApertureValid=true;
		}else{
			System.out.println("Aperture is not valid");
		}
		
		if( shutSpeed != null && !shutSpeed.isEmpty()){
			shutterSpeed= shutSpeed;
			System.out.println("Shutter Speed is valid");
			isShutterSpeedValid=true;
		}else{
			System.out.println("Shutter speed is not valid");
		}
		
		if( isoNumber != 0 ){
			iso = isoNumber;
			System.out.println("Iso  is valid");
			isIsoValid=true;
		}else{
			System.out.println("Iso is not valid");
		}
		
		if( fLength != 0 ){
			focalLength = fLength;
			System.out.println("Focal Length is valid");
			isFocalLengthValid=true;
		}else{
			System.out.println(" Focal Length is not valid");
		}
		
		if( focus != 0){
			zoom = focus;
			System.out.println("Zoom is valid");
			isZoomValid=true;
		}else{
			System.out.println("Zoom is not valid");
		}
		
		if( stabilize != null && !stabilize.isEmpty()){
			stabilization= stabilize;
			System.out.println("stabilization is valid");
			isStabilizationValid=true;
		}else{
			System.out.println("stabilization is not valid");
		}
		
		if( frRate != null && !frRate.isEmpty()){
			frameRate= frRate;
			System.out.println("frameRate is valid");
			isFrameRateValid=true;
		}else{
			System.out.println("frameRate is not valid");
		}
		
		if( whBalance != null && !whBalance.isEmpty()){
			whiteBalance= whBalance;
			System.out.println("whiteBalance is valid");
			isWhiteBalanceValid=true;
		}else{
			System.out.println("whiteBalance is not valid");
		}
		
		if(isResolutionVaild ==true && isBrandValid ==true && isApertureValid==true && isShutterSpeedValid==true && isIsoValid==true && isFocalLengthValid==true && isZoomValid==true && isStabilizationValid==true && isFrameRateValid==true && isWhiteBalanceValid==true){
			isCameraCreate =true;
		}else{
			System.out.println("The Camera is not valid.");
		}
		
		return isCameraCreate;
	}
	
	public static void getCameraDetails(){
		System.out.println("Resolution of camera : "+ resolution);
		System.out.println("Brand Name of Camera:" + brandName);
		System.out.println("Aperture of Camera:"+ aperture);
		System.out.println("Shutter Speed is : "+shutterSpeed);
		System.out.println("Iso of camera: "+ iso);
		System.out.println("Focal Length is: "+ focalLength);
		System.out.println("Zoom is: "+ zoom);
		System.out.println("Stabilization is: "+ stabilization);
		System.out.println("Frame Rate is:"+ frameRate);
		System.out.println("WhiteBalance is:"+whiteBalance);
	}
}