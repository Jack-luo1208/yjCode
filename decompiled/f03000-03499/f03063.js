function ResizeObserverSize(arg0, arg1) {
  const obj = Object.create(new.target.prototype);
  obj._inlineSize = arg0;
  obj._blockSize = arg1;
  return obj;
}
