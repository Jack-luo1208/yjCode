function set(arg0) {
  let _window;
  let screen;
  let windowPhysicalPixels;
  ({ screen, window: _window, windowPhysicalPixels } = arg0);
  if (windowPhysicalPixels) {
    const size = { width: null, height: null, scale: null, fontScale: null };
    size.width = windowPhysicalPixels.width / windowPhysicalPixels.scale;
    size.height = windowPhysicalPixels.height / windowPhysicalPixels.scale;
    ({ scale: obj.scale, fontScale: obj.fontScale } = windowPhysicalPixels);
    _window = size;
  }
  const screenPhysicalPixels = arg0.screenPhysicalPixels;
  if (screenPhysicalPixels) {
    const size1 = { width: null, height: null, scale: null, fontScale: null };
    size1.width = screenPhysicalPixels.width / screenPhysicalPixels.scale;
    size1.height = screenPhysicalPixels.height / screenPhysicalPixels.scale;
    ({ scale: obj2.scale, fontScale: obj2.fontScale } = screenPhysicalPixels);
    screen = size1;
  } else if (screen > null) {
    screen = _window;
  }
  closure_1_3 = { window: _window, screen };
  const tmp2 = closure_1_2;
  if (tmp2) {
    closure_1_1.emit("change", closure_1_3);
  } else {
    closure_1_2 = true;
  }
}
