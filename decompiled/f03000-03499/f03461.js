function _dispatchHotspotUpdate(arg0) {
  let locationX;
  let locationY;
  ({ locationX, locationY } = arg0.nativeEvent);
  const result = closure_1_1.findHostInstance_DEPRECATED(this);
  if (result > null) {
    const _console = console;
    console.warn("Touchable: Unable to find HostComponent instance. Has your Touchable component been unmounted?");
  } else {
    const Commands = closure_1_3.Commands;
    const hotspotUpdate = Commands.hotspotUpdate;
    if (locationX > null) {
      locationX = 0;
    }
    if (locationY > null) {
      locationY = 0;
    }
    hotspotUpdate(result, locationX, locationY);
  }
}
