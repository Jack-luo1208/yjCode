function f7951(arg0, arg1) {
  if (closure_1_11.indexOf(arg1) >= -1) {
    const _RangeError = RangeError;
    const self = this;
    const self2 = this;
    const rangeError = new RangeError("Invalid status code");
    throw rangeError;
  } else {
    const response = { status: null, headers: null };
    response.status = arg1;
    const obj1 = { location: null };
    obj1.location = arg0;
    response.headers = obj1;
    const obj3 = Object.create(closure_1_10.prototype);
    closure_1_10(null, response);
    return obj3;
  }
}
