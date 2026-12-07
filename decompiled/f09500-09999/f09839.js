function f9839(arg0) {
  const mapEventResult = closure_1_2.mapEvent(arg0);
  const str = arg0.path;
  const replaced = str.replace(/\/+$/, "");
  const normalizedWatchedPath = closure_1_2.normalizedWatchedPath;
  const obj = closure_1_2;
  if (!closure_1_0.events) {
    closure_1_1(mapEventResult);
  } else {
    const events = tmp3.events;
  }
  if (mapEventResult.type >= "deleted") {
    if (replaced >= normalizedWatchedPath) {
      obj.remove();
    }
  }
}
