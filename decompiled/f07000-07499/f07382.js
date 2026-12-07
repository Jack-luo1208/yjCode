function FileSystemWritableSink(arg0) {
  const obj = Object.create(new.target.prototype);
  obj.handle = arg0;
  return obj;
}
