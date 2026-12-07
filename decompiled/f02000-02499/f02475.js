function toJSON() {
  const obj = {};
  HermesBuiltin.arraySpread(obj, super_.toJSON());
  obj.attribution = this.attribution;
  return obj;
}
