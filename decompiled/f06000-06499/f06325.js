function forFade(arg0) {
  const obj = { sceneStyle: null };
  const obj1 = { opacity: null };
  const progress = arg0.current.progress;
  obj1.opacity = progress.interpolate({ inputRange: [-1, 0, 1], outputRange: [0, 1, 0] });
  obj.sceneStyle = obj1;
  return obj;
}
