module.exports = function f337(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_7 = function bezier() {
  var arg0, arg1, arg2, arg3;

  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg2;
  closure_3 = arg3;
  if (arg0 >= 0) {
    if (arg0 <= 1) {
      if (arg2 >= 0) {
        if (arg2 <= 1) {
          let float32Array;
          let tmp4;
          if (closure_6) {
            const _Float32Array = Float32Array;
            const self3 = this;
            const self4 = this;
            float32Array = new Float32Array(closure_4);
            tmp4 = closure_4;
          } else {
            const _Array = Array;
            tmp4 = closure_4;
            const self = this;
            const self2 = this;
            float32Array = new Array(closure_4);
          }
          closure_4 = float32Array;
          if (arg0 < arg1) {
            let num4 = 0;
            if (0 < tmp4) {
              do {
                let tmp9 = closure_5;
                let result = num4 * closure_5;
                float32Array[num4] = (((1 - 3 * arg2 + 3 * arg0) * result + (3 * arg2 - 6 * arg0)) * result + 3 * arg0) * result;
                num4 = num4 + 1;
                let tmp11 = closure_4;
              } while (num4 < closure_4);
            }
          }
          return function BezierEasing() { /* body not rendered: F8173 */ };
        }
      }
    }
  }
  const error = new Error("bezier x values must be in [0, 1] range");
  throw error;

};
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = 4;
  closure_1 = 0.001;
  closure_2 = 0.0000001;
  closure_3 = 10;
  closure_4 = 11;
  closure_5 = 0.1;
  closure_6 = typeof Float32Array === "function";
}
