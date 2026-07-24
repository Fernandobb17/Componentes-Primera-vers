//=====================================================
// ELEMENTOS HTML
//=====================================================

//=====================================================
// SERVO 1 uifcijoew
//=====================================================

const slider1 = document.getElementById("slider1");
const angleValue1 = document.getElementById("angleValue1");
const arm1 = document.getElementById("arm1");

//=====================================================
// SERVO 2
//=====================================================

const slider2 = document.getElementById("slider2");
const angleValue2 = document.getElementById("angleValue2");
const arm2 = document.getElementById("arm2");

//---------------- Stepper -------------

const stepperSlider = document.getElementById("stepperSlider");
const stepperValue = document.getElementById("stepperValue");

//---------------- Bomba ---------------

const pumpSwitch = document.getElementById("pumpSwitch");
const pumpStatus = document.getElementById("pumpStatus");

//---------------- Ventiladores --------

const fanAutomatic = document.getElementById("fanAutomatic");

const fan1Switch = document.getElementById("fan1Switch");
const fan2Switch = document.getElementById("fan2Switch");

const fan1Status = document.getElementById("fan1Status");
const fan2Status = document.getElementById("fan2Status");

//---------------- DHT11 ----------------

const temperature1 = document.getElementById("temperature1");
const humidity1 = document.getElementById("humidity1");

const temperature2 = document.getElementById("temperature2");
const humidity2 = document.getElementById("humidity2");

//----------------- MQ135 ---------------

const airQuality1 = document.getElementById("airQuality1");
const airQuality2 = document.getElementById("airQuality2");

const airState1 = document.getElementById("airState1");
const airState2 = document.getElementById("airState2");

//------- SENSOR NIVEL DE AGUA ----------

const waterLevel =
    document.getElementById("waterLevel");

const waterPercent =
    document.getElementById("waterPercent");

const waterStatus =
    document.getElementById("waterStatus");

const waterProgress =
    document.getElementById("waterProgress");

//-------------------------------------------------
// SENSOR ULTRASÓNICO
//-------------------------------------------------

const foodDistance =
    document.getElementById("foodDistance");

const foodPercent =
    document.getElementById("foodPercent");

const foodStatus =
    document.getElementById("foodStatus");

const foodProgress =
    document.getElementById("foodProgress");

//---------------- LEDs ----------------

const automaticSwitch = document.getElementById("automaticSwitch");

const room1Switch = document.getElementById("room1Switch");
const room2Switch = document.getElementById("room2Switch");

const room1Status = document.getElementById("room1Status");
const room2Status = document.getElementById("room2Status");

//---------------- General -------------

const status = document.getElementById("status");

//=====================================================
// VARIABLES
//=====================================================

let timerServo1 = null;
let timerServo2 = null;
let timerStepper = null;

//=====================================
// SERVO 1
//=====================================

slider1.addEventListener("input", () => {

    const angle = Number(slider1.value);

    angleValue1.textContent = angle;

    arm1.style.transform = `rotate(${angle}deg)`;

    clearTimeout(timerServo1);

    timerServo1 = setTimeout(() => {

        sendServo1(angle);

    }, 200);

});

async function sendServo1(angle) {

    try {

        const response = await fetch("/api/servo", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                angle: angle
            })

        });

        const data = await response.json();

        status.innerHTML =
            "Servo 1: " + data.angle + "°";

    }
    catch {

        status.innerHTML =
            "Error Servo 1";

    }

}

//=====================================
// SERVO 2
//=====================================

slider2.addEventListener("input", () => {

    const angle = Number(slider2.value);

    angleValue2.textContent = angle;

    arm2.style.transform = `rotate(${angle}deg)`;

    clearTimeout(timerServo2);

    timerServo2 = setTimeout(() => {

        sendServo2(angle);

    }, 200);

});

async function sendServo2(angle) {

    try {

        const response = await fetch("/api/servo2", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                angle: angle
            })

        });

        const data = await response.json();

        status.innerHTML =
            "Servo 2: " + data.angle + "°";

    }
    catch {

        status.innerHTML =
            "Error Servo 2";

    }

}

//=====================================================
// STEPPER
//=====================================================

stepperSlider.addEventListener("input", () => {

    const position =
        Number(stepperSlider.value);

    stepperValue.textContent =
        position;

    clearTimeout(timerStepper);

    timerStepper = setTimeout(() => {

        sendStepper(position);

    }, 200);

});

async function sendStepper(position) {

    try {

        const response = await fetch("/api/stepper", {

            method: "POST",

            headers: {

                "Content-Type": "application/json"

            },

            body: JSON.stringify({

                position: position

            })

        });

        const data = await response.json();

        status.innerHTML =
            "Stepper: " + data.position;

    }

    catch {

        status.innerHTML =
            "Error Stepper";

    }

}

//=====================================================
// VENTILADORES
//=====================================================

fanAutomatic.addEventListener("change", sendFan);

fan1Switch.addEventListener("change", sendFan);

fan2Switch.addEventListener("change", sendFan);

async function sendFan() {

    try {

        const response = await fetch("/api/fan", {

            method: "POST",

            headers: {

                "Content-Type": "application/json"

            },

            body: JSON.stringify({

                fan1: fan1Switch.checked,

                fan2: fan2Switch.checked,

                automatic: fanAutomatic.checked

            })

        });

        const data = await response.json();

        fanAutomatic.checked = data.automatic;

        fan1Switch.checked = data.fan1;

        fan2Switch.checked = data.fan2;

        fan1Status.innerHTML =
            data.fan1 ?
            "ENCENDIDO" :
            "APAGADO";

        fan2Status.innerHTML =
            data.fan2 ?
            "ENCENDIDO" :
            "APAGADO";

        fan1Switch.disabled = data.automatic;

        fan2Switch.disabled = data.automatic;

        status.innerHTML =
            "Ventiladores actualizados";

    }

    catch {

        status.innerHTML =
            "Error Ventiladores";

    }

}

//=====================================================
// BOMBA
//=====================================================

pumpSwitch.addEventListener("change", () => {

    sendPump();

});

async function sendPump() {

    try {

        const response = await fetch("/api/pump", {

            method: "POST",

            headers: {

                "Content-Type": "application/json"

            },

            body: JSON.stringify({

                enabled: pumpSwitch.checked

            })

        });

        const data = await response.json();

        pumpStatus.innerHTML =
            data.enabled ?
            "ENCENDIDA" :
            "APAGADA";

        status.innerHTML =
            "Bomba actualizada";

    }

    catch {

        status.innerHTML =
            "Error Bomba";

    }

}

//=====================================================
// LEDS
//=====================================================

automaticSwitch.addEventListener(
    "change",
    sendLed
);

room1Switch.addEventListener(
    "change",
    sendLed
);

room2Switch.addEventListener(
    "change",
    sendLed
);

async function sendLed() {

    try {

        const response = await fetch("/api/led", {

            method: "POST",

            headers: {

                "Content-Type": "application/json"

            },

            body: JSON.stringify({

                room1Led: room1Switch.checked,

                room2Led: room2Switch.checked,

                automatic: automaticSwitch.checked

            })

        });

        const data = await response.json();

        room1Switch.checked =
            data.room1Led;

        room2Switch.checked =
            data.room2Led;

        automaticSwitch.checked =
            data.automatic;

        room1Status.innerHTML =
            data.room1Led ?
            "ENCENDIDA" :
            "APAGADA";

        room2Status.innerHTML =
            data.room2Led ?
            "ENCENDIDA" :
            "APAGADA";

        status.innerHTML =
            "Luces actualizadas";

    }

    catch {

        status.innerHTML =
            "Error LED";

    }

}

function getAirQualityText(value){

    if(value < 1200)
        return "🟢 Excelente";

    if(value < 2000)
        return "🟡 Buena";

    if(value < 2800)
        return "🟠 Regular";

    if(value < 3400)
        return "🔴 Mala";

    return "⚫ Muy Mala";

}

function getWaterStatus(percent){

    if(percent <= 10)
        return "🔴 Vacío";

    if(percent <= 35)
        return "🟠 Bajo";

    if(percent <= 70)
        return "🟡 Medio";

    return "🟢 Lleno";

}

function waterToPercent(value){

    let percent = Math.round(
        (value / 4095) * 100
    );

    percent = Math.max(
        0,
        Math.min(100, percent)
    );

    return percent;

}

function foodToPercent(distance){

    const maxDistance = 30;

    let percent =
        ((maxDistance - distance) * 100) /
        maxDistance;

    percent = Math.max(
        0,
        Math.min(100, Math.round(percent))
    );

    return percent;

}

function getFoodStatus(percent){

    if(percent <= 10)
        return "🔴 Vacío";

    if(percent <= 30)
        return "🟠 Poco alimento";

    if(percent <= 70)
        return "🟡 Nivel medio";

    return "🟢 Suficiente";

}
//=====================================================
// ACTUALIZAR DISPOSITIVOS
//=====================================================

async function refreshDevices() {

    try {

        const response = await fetch("/api/devices");

        const data = await response.json();

        //------------------------
        // Servo 1
        //------------------------

        slider1.value = data.servo.angle;

        angleValue1.textContent = data.servo.angle;

        arm1.style.transform =
            `rotate(${data.servo.angle}deg)`;

        //------------------------
        // Servo 2
        //------------------------

        slider2.value = data.servo2.angle;

        angleValue2.textContent = data.servo2.angle;

        arm2.style.transform =
            `rotate(${data.servo2.angle}deg)`;

        //-------------------------------------------------
        // STEPPER
        //-------------------------------------------------

        stepperSlider.value =
            data.stepper.position;

        stepperValue.textContent =
            data.stepper.position;

        //-------------------------------------------------
        // BOMBA
        //-------------------------------------------------

        pumpSwitch.checked =
            data.pump.enabled;

        pumpStatus.innerHTML =
            data.pump.enabled ?
            "ENCENDIDA" :
            "APAGADA";

        //-------------------------------------------------
        // VENTILADORES
        //-------------------------------------------------

        fanAutomatic.checked =
            data.fan.automatic;

        fan1Switch.checked =
            data.fan.fan1;

        fan2Switch.checked =
            data.fan.fan2;

        fan1Status.innerHTML =
            data.fan.fan1 ?
            "ENCENDIDO" :
            "APAGADO";

        fan2Status.innerHTML =
            data.fan.fan2 ?
            "ENCENDIDO" :
            "APAGADO";

        fan1Switch.disabled =
            data.fan.automatic;

        fan2Switch.disabled =
            data.fan.automatic;

        //-------------------------------------------------
        // DHT11
        //-------------------------------------------------

        temperature1.innerHTML =
            data.dht.temperature1.toFixed(1);

        humidity1.innerHTML =
            data.dht.humidity1.toFixed(0);

        temperature2.innerHTML =
            data.dht.temperature2.toFixed(1);

        humidity2.innerHTML =
            data.dht.humidity2.toFixed(0);

        //-------------------------------------------------
        // MQ135
        //-------------------------------------------------

        airQuality1.innerHTML =
            data.mq135.airQuality1;

        airQuality2.innerHTML =
            data.mq135.airQuality2;

        airState1.innerHTML =
            getAirQualityText(
                data.mq135.airQuality1
            );

        airState2.innerHTML =
            getAirQualityText(
                data.mq135.airQuality2
            );

        //-------------------------------------------------
        // SENSOR NIVEL DE AGUA
        //-------------------------------------------------

        const level = data.water.level;

        const waterPercentValue = waterToPercent(level);

        waterLevel.innerHTML = level;

        waterPercent.innerHTML = waterPercentValue;

        waterStatus.innerHTML =
            getWaterStatus(waterPercentValue);

        waterProgress.value = waterPercentValue;

            //-------------------------------------------------
            // SENSOR ULTRASÓNICO
            //-------------------------------------------------

        const distance =
            data.ultrasonic.distance;

        const foodPercentValue =
            foodToPercent(distance);

        foodDistance.innerHTML =
            distance.toFixed(1);

        foodPercent.innerHTML =
            foodPercentValue;

        foodStatus.innerHTML =
            getFoodStatus(foodPercentValue);

        foodProgress.value =
            foodPercentValue;
        //-------------------------------------------------
        // LEDS
        //-------------------------------------------------

        room1Switch.checked =
            data.led.room1Led;

        room2Switch.checked =
            data.led.room2Led;

        automaticSwitch.checked =
            data.led.automatic;

        room1Status.innerHTML =
            data.led.room1Led ?
            "ENCENDIDA" :
            "APAGADA";

        room2Status.innerHTML =
            data.led.room2Led ?
            "ENCENDIDA" :
            "APAGADA";

        // Si está en automático,
        // el usuario no puede cambiar las luces.

        room1Switch.disabled =
            data.led.automatic;

        room2Switch.disabled =
            data.led.automatic;

    }

    catch (e) {

        console.log(e);

        status.innerHTML =
            "Error de comunicación";

    }

}

//=====================================================
// REFRESH AUTOMÁTICO
//=====================================================

setInterval(refreshDevices, 1000);

refreshDevices();

// =====================================================
// MONITOREO DE CLIMA AUTOMÁTICO
// =====================================================

function updateClimateStatus(data) {
    
    const message = document.getElementById("climateMessage");
    let statusText = "";
    
    // Verificar Sala 1
    if (data.dht.temperature1 > 28) {
        statusText += "🔴 Sala 1: Temperatura alta! ";
    }
    if (data.dht.humidity1 > 70) {
        statusText += "🔴 Sala 1: Humedad alta! ";
    }
    if (data.mq135.airQuality1 > 2000) {
        statusText += "🔴 Sala 1: Aire deficiente! ";
    }
    
    // Verificar Sala 2
    if (data.dht.temperature2 > 28) {
        statusText += "🔴 Sala 2: Temperatura alta! ";
    }
    if (data.dht.humidity2 > 70) {
        statusText += "🔴 Sala 2: Humedad alta! ";
    }
    if (data.mq135.airQuality2 > 2000) {
        statusText += "🔴 Sala 2: Aire deficiente! ";
    }
    
    if (statusText === "") {
        statusText = "✅ Todas las condiciones normales";
    }
    
    message.textContent = statusText;
}

// Modificar refreshDevices para incluir climate status
const originalRefreshDevices = refreshDevices;
refreshDevices = async function() {
    await originalRefreshDevices();
    
    try {
        const response = await fetch("/api/devices");
        const data = await response.json();
        updateClimateStatus(data);
    } catch(e) {
        console.log("Error actualizando estado climático");
    }
};