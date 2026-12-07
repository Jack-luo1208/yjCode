function forShift(arg0) {
  const current = arg0.current;
  const obj = { sceneStyle: null };
  const obj1 = { opacity: null, transform: null };
  const progress = current.progress;
  obj1.opacity = progress.interpolate({ inputRange: [-1, 0, 1], outputRange: [0, 1, 0] });
  const obj4 = { translateX: null };
  const progress2 = current.progress;
  obj4.translateX = progress2.interpolate({ inputRange: [-1, 0, 1], outputRange: [-50, 0, 50] });
  const items = [];
  items[0] = obj4;
  obj1.transform = items;
  obj.sceneStyle = obj1;
  return obj;
}
