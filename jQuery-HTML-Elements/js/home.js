$(document).ready(onReady);

function onReady() {

    $("H1").addClass('text-center');
    $("H2").addClass('text-center');
    $("#myBanner").addClass("page-header")
    $('#yellowHeading').text("Yellow Team")

	$('#yellowHeading').css('background-color','yellow');
	$('#yellowTeamList').css('background-color','yellow');

    $('#orangeHeading').css('background-color','orange');
    $('#orangeTeamList').css('background-color','orange');

	$('#blueHeading').css('background-color','blue');
	$('#blueTeamList').css('background-color','blue');

	$('#redHeading').css('background-color','red');
	$('#redTeamList').css('background-color','red');

	$('#yellowTeamList').append("<li>Joseph Banks</li>");
	$('#yellowTeamList').append("<li>Simon Jones</li>");
	$('#oops').hide();

	$('#footerPlaceholder').remove();

	$('footer').append("<p class = 'text-center'>Dan Huynh danh8953@gmail.com</p>").css('font-size',24).css('font-family','Courier');
	// $('#footer').append("<h1 id = "Info" class = "text-center">Dan Huynh</h1>").css('font-size',100);
}