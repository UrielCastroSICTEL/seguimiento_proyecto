
function redirigir(url) {
	window.location.href = url;
}

function eviarEmailMesa() {
	window.open('mailto:mesadeayuda@sictel.com.com?subject=Error en aplicativo middleware');
}

var isVisible = true;


function signup(){
    $('.pinkbox').css('transform', 'translateX(80%)');
    $('.signin').addClass('nodisplay');
    $('.signup').removeClass('nodisplay');
}

function signin(){
    $('.pinkbox').css('transform', 'translateX(0%)');
    $('.signup').addClass('nodisplay');
    $('.signin').removeClass('nodisplay');
}

function loadLogin(){

    $('.welcome').addClass('nodisplay');
    $('.buttonPass').hide();
    $('.title_b').hide();
    $('.title').hide();
    $('.desc').hide();
    $('label').hide();
    $('#btnSignin').hide();

    setTimeout(function() {
        $('.welcome').removeClass('nodisplay');/* width: 320px;  height: 500px; */
        $('.welcome').transition({scale: 0.2}, 0, 'ease' );
        $('.pinkbox').transition({scale: 0.001}, 0, 'ease' );
        
        if ($(window).width() <= 615) {
            if ($(window).height() <= 520) {
                $('.logo').transition({scale: 2, x: 0, y: 5}, 0, 'ease' );
            } else {
                $('.logo').transition({scale: 2.5, x: 0, y: 60}, 0, 'ease' );
            }             
        } else {
            if ($(window).height() <= 520) {
                $('.logo').transition({scale: 2, x: -85, y: 5}, 0, 'ease' );
            } else {
                $('.logo').transition({scale: 3, x: -65, y: 5}, 0, 'ease' );
            }   
        }
        
        $('.pinkbox').transition({scale: 1}, 2000, 'ease' );
        $('.welcome').transition({scale: 1}, 2000, 'ease' );
        $('.logo').transition({scale: 1, x: 0, y: 0}, 2000, 'ease' );
        setTimeout(function() {
            $('.title').show(1000, 'linear');
            $('.buttonPass').show(1000, 'linear');
            $('.desc').show(1000, 'linear');
            $('label').show(500);
            $('.title_b').show(500);
            $('#btnSignin').show(500);
        }, 1500);
    }, 10)
}

function passView(){

    if (isVisible) {
        isVisible = false;      
        $('#password').attr("type", "text");
        $('#btnViewPass').html('<svg viewBox="0 0 16 16"><use xlink:href="#btn_eje_c"></use></svg>');
    } else {
        isVisible = true;
        $('#password').attr("type", "password");
        $('#btnViewPass').html('<svg viewBox="0 0 16 16"><use xlink:href="#btn_eje_o"></use></svg>');
    }

}