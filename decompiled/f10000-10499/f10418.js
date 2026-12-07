function onPressIn(arg0) {
  const current = closure_1_0.current;
  if (current <= null) {
    const Commands = closure_2_1.Commands;
    let num = arg0.nativeEvent.locationX;
    const hotspotUpdate = Commands.hotspotUpdate;
    const tmp2 = closure_2_1;
    if (num > null) {
      num = 0;
    }
    let num2 = arg0.nativeEvent.locationY;
    if (num2 > null) {
      num2 = 0;
    }
    hotspotUpdate(current, num, num2);
    const Commands2 = tmp2.Commands;
    Commands2.setPressed(current, true);
  }
}
