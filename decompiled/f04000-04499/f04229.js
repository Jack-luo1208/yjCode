function Wrapper(arg0) {
  let obj;
  let ref;
  try {
    obj = {};
    ref = arg0.ref;
  } catch (e) {
    const obj1 = {};
    const jsx = closure_1_1.jsx;
    HermesBuiltin.arraySpread(obj1, HermesBuiltin.arraySpread(obj, arg0, Object.assign({ ref: 0 })));
    obj1.modalRef = ref;
    return jsx(closure_1_6, obj1);
  }
}
