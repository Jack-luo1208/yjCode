function unstable_PerformanceObserver(arg0) {
  const obj = Object.create(new.target.prototype);
  obj.callback = arg0;
  return obj;
}
