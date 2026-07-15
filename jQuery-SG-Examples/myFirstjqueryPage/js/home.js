// Run a named function when the document is ready.
function handleReady() {
    // alert("Ready to go2!");
    //  $("H1").toggle();
    $('#emptyDiv').append('<p>A new paragraph of text</p>');
    $("H1").css('color','blue');
    $('#myDiv').css({ 'width': '400', 'background-color': 'CornflowerBlue' });
    $('#newButton').addClass('btn btn-dark');
}

 
$(document).ready(handleReady);

$("#toggleH2s").on("click",function(){
    $("h2").toggle("slow");
    // $(this).css('color','blue')
    // toggleColor($(this));
});


function toggleColor(object){
    alert(object.css('color'))
    // if (object.css('color') == 'rgb(0,0,0)'){
    //     object.css('color','rgb(0,0,255)');
    // }
    // else{
    //     object.css('color','rgb(0,0,0)');
    // }
    $(this).css('color','blue')

}


$("div").hover(
    // in callback
    function () {
        $(this).css("background-color", "Red");
    },
    // out callback
    function () {
        $(this).css("background-color", "Green");
    }
);