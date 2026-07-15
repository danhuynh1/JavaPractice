function onReady() {
	 $("#minneapolisInfoDiv").hide();
 	 $("#minneapolisWeather").hide();
 	 $("#louisvilleInfoDiv").hide();
  	 $("#louisvilleWeather").hide();
 	 $("#akronInfoDiv").hide();
  	 $("#akronWeather").hide(); 
}

let showWeather = false;
$(document).ready(onReady);

$("#akronButton").on("click",function(){
	onReady()
    $("#mainInfoDiv").hide();
 	$("#akronInfoDiv").show('fast');
	 if (showWeather){
		$("#akronWeather").show();
 	}


});

$("#akronWeatherButton").on("click",function(){
    $("#akronWeather").toggle('fast');
    showWeather = !showWeather;
});

$("#minneapolisButton").on("click",function(){
	onReady()
    $("#mainInfoDiv").hide();
 	$("#minneapolisInfoDiv").show('fast');
	 if (showWeather){
		$("#minneapolisWeather").show();
 	}
});

$("#minneapolisWeatherButton").on("click",function(){
    $("#minneapolisWeather").toggle('fast');
    showWeather = !showWeather;


});


$("#louisvilleButton").on("click",function(){
	onReady()
    $("#mainInfoDiv").hide();
 	$("#louisvilleInfoDiv").show('fast');
 	    	if (showWeather){
		$("#louisvilleWeather").show();
 	}
});

$("#louisvilleWeatherButton").on("click",function(){
    $("#louisvilleWeather").toggle('fast');
    showWeather = !showWeather;

});

$("#mainButton").on("click",function(){
	onReady();
    $("#mainInfoDiv").show('fast');

});


$("td").hover(
    // in callback
    function () {
        $(this).css("background-color", "WhiteSmoke");
    },
    // out callback
    function () {
        $(this).css("background-color", "White");
    }
);

