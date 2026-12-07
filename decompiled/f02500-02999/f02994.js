function IntersectionObserverEntry(arg0, arg1) {
  const obj = Object.create(new.target.prototype);
  obj._nativeEntry = arg0;
  obj._target = arg1;
  return obj;
}
