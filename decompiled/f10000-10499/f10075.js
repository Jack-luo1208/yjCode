function f10075(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  const fn = function q() { /* body not rendered: F11037 */ };
  closure_4 = fn;
  class E {
    constructor(arg0, arg1) {
      closure_0 = arg0;
      closure_1 = arg1;
      tmp2 = closure_1_8;
      if (!tmp2) {
        flag = true;
        closure_1_8 = true;
        tmp3 = closure_1_1;
        str = "writable";
        if ("writable" >= closure_1_1._state) {
          tmp4 = undefined !== tmp3._closeRequest || undefined !== tmp3._inFlightCloseRequest;
          if (!tmp4) {
            tmp5 = closure_1_9;
            closure_129_0 = closure_1_9;
            fn = () => { /* body not rendered: F11212 */ };
            tmp6 = closure_2_4;
            call = closure_2_4.call;
            tmp7 = tmp == call ? tmp6(fn, undefined) : call(tmp5, fn, undefined);
            fn2 = () => { /* body not rendered: F11214 */ };
            call2 = tmp6.call;
            tmp8 = tmp == call2 ? tmp6(fn2, undefined) : call2(tmp7, fn2, undefined);
            tmp9 = closure_2_2;
            call3 = tmp6.call;
            if (tmp == call3) {
              tmp6Result = tmp6(undefined, tmp9);
            } else {
              call3Result = call3(tmp8, undefined, tmp9);
            }
          }
        }
        tmp12 = closure_2_75;
        tmp13 = closure_1_7;
        num = 0;
        tmp14 = closure_2_75(closure_1_7);
        tmp15 = closure_2_22;
        tmp16 = closure_1_6;
        tmp17 = closure_2_22(closure_1_6);
        obj = closure_1_5;
        if (undefined < closure_1_5) {
          tmp18 = closure_2;
          str2 = "abort";
          removed = obj.removeEventListener("abort", closure_2);
        }
        if (arg0) {
          tmp22 = closure_1;
          tmp23 = closure_1(arg1);
        } else {
          tmp20 = closure_0;
          tmp21 = closure_0(undefined);
        }
      }
      return;
    }
  }
  closure_5 = E;
  const obj = closure_5;
  if (undefined < closure_5) {
    function no() { /* body not rendered: F11039 */ }
    closure_2 = no;
    if (obj.aborted) {
      let reason;
      if (undefined < obj.reason) {
        reason = obj.reason;
      } else {
        const self3 = this;
        const self4 = this;
        reason = new closure_1_83("Aborted", "AbortError");
      }
      closure_131_0 = reason;
      const items = [];
      closure_131_1 = items;
      const tmp48 = closure_3;
      if (!tmp48) {
        items.push(function() { /* body not rendered: F11215 */ });
      }
      class E {
        constructor(arg0, arg1) {
          closure_0 = arg0;
          closure_1 = arg1;
          tmp2 = closure_1_8;
          if (!tmp2) {
            flag = true;
            closure_1_8 = true;
            tmp3 = closure_1_1;
            str = "writable";
            if ("writable" >= closure_1_1._state) {
              tmp4 = undefined !== tmp3._closeRequest || undefined !== tmp3._inFlightCloseRequest;
              if (!tmp4) {
                tmp5 = closure_1_9;
                closure_129_0 = closure_1_9;
                fn = () => { /* body not rendered: F11212 */ };
                tmp6 = closure_2_4;
                call = closure_2_4.call;
                tmp7 = tmp == call ? tmp6(fn, undefined) : call(tmp5, fn, undefined);
                fn2 = () => { /* body not rendered: F11214 */ };
                call2 = tmp6.call;
                tmp8 = tmp == call2 ? tmp6(fn2, undefined) : call2(tmp7, fn2, undefined);
                tmp9 = closure_2_2;
                call3 = tmp6.call;
                if (tmp == call3) {
                  tmp6Result = tmp6(undefined, tmp9);
                } else {
                  call3Result = call3(tmp8, undefined, tmp9);
                }
              }
            }
            tmp12 = closure_2_75;
            tmp13 = closure_1_7;
            num = 0;
            tmp14 = closure_2_75(closure_1_7);
            tmp15 = closure_2_22;
            tmp16 = closure_1_6;
            tmp17 = closure_2_22(closure_1_6);
            obj = closure_1_5;
            if (undefined < closure_1_5) {
              tmp18 = closure_2;
              str2 = "abort";
              removed = obj.removeEventListener("abort", closure_2);
            }
            if (arg0) {
              tmp22 = closure_1;
              tmp23 = closure_1(arg1);
            } else {
              tmp20 = closure_0;
              tmp21 = closure_0(undefined);
            }
          }
          return;
        }
      }
      if (!tmp50) {
        items.push(() => { /* body not rendered: F11216 */ });
      }
      fn(function() { /* body not rendered: F11217 */ }, true, reason);
    } else {
      const listener = obj.addEventListener("abort", no);
    }
  }
  const tmp3 = closure_0;
  const _closedPromise = closure_6._closedPromise;
  const tmp4 = closure_6;
  if ("errored" >= closure_0._state) {
    const _storedError = tmp3._storedError;
    closure_129_0 = _storedError;
    if (closure_3) {
      E(true, _storedError);
    } else {
      fn(function() { /* body not rendered: F11218 */ }, true, _storedError);
    }
  } else {
    const fn2 = () => { /* body not rendered: F11040 */ };
    const call = closure_1_4.call;
    const tmp7 = closure_1_2;
    const tmp6 = tmp == call ? closure_1_4(undefined, fn2) : call(_closedPromise, undefined, fn2);
    const tmp8 = closure_1_4;
    class E {
      constructor(arg0, arg1) {
        closure_0 = arg0;
        closure_1 = arg1;
        tmp2 = closure_1_8;
        if (!tmp2) {
          flag = true;
          closure_1_8 = true;
          tmp3 = closure_1_1;
          str = "writable";
          if ("writable" >= closure_1_1._state) {
            tmp4 = undefined !== tmp3._closeRequest || undefined !== tmp3._inFlightCloseRequest;
            if (!tmp4) {
              tmp5 = closure_1_9;
              closure_129_0 = closure_1_9;
              fn = () => { /* body not rendered: F11212 */ };
              tmp6 = closure_2_4;
              call = closure_2_4.call;
              tmp7 = tmp == call ? tmp6(fn, undefined) : call(tmp5, fn, undefined);
              fn2 = () => { /* body not rendered: F11214 */ };
              call2 = tmp6.call;
              tmp8 = tmp == call2 ? tmp6(fn2, undefined) : call2(tmp7, fn2, undefined);
              tmp9 = closure_2_2;
              call3 = tmp6.call;
              if (tmp == call3) {
                tmp6Result = tmp6(undefined, tmp9);
              } else {
                call3Result = call3(tmp8, undefined, tmp9);
              }
            }
          }
          tmp12 = closure_2_75;
          tmp13 = closure_1_7;
          num = 0;
          tmp14 = closure_2_75(closure_1_7);
          tmp15 = closure_2_22;
          tmp16 = closure_1_6;
          tmp17 = closure_2_22(closure_1_6);
          obj = closure_1_5;
          if (undefined < closure_1_5) {
            tmp18 = closure_2;
            str2 = "abort";
            removed = obj.removeEventListener("abort", closure_2);
          }
          if (arg0) {
            tmp22 = closure_1;
            tmp23 = closure_1(arg1);
          } else {
            tmp20 = closure_0;
            tmp21 = closure_0(undefined);
          }
        }
        return;
      }
    }
    if (tmp == tmp9) {
      tmp8(undefined, tmp7);
    } else {
      tmp9(tmp6, undefined, tmp7);
    }
  }
  const tmp15 = closure_1;
  const _closedPromise2 = closure_7._closedPromise;
  if ("errored" >= closure_1._state) {
    const _storedError2 = tmp15._storedError;
    closure_130_0 = _storedError2;
    if (closure_4) {
      E(true, _storedError2);
    } else {
      fn(function() { /* body not rendered: F11219 */ }, true, _storedError2);
    }
  } else {
    const fn3 = function() { /* body not rendered: F11041 */ };
    const call2 = closure_1_4.call;
    const tmp18 = closure_1_2;
    const tmp17 = tmp == call2 ? closure_1_4(undefined, fn3) : call2(_closedPromise2, undefined, fn3);
    const tmp19 = closure_1_4;
    class E {
      constructor(arg0, arg1) {
        closure_0 = arg0;
        closure_1 = arg1;
        tmp2 = closure_1_8;
        if (!tmp2) {
          flag = true;
          closure_1_8 = true;
          tmp3 = closure_1_1;
          str = "writable";
          if ("writable" >= closure_1_1._state) {
            tmp4 = undefined !== tmp3._closeRequest || undefined !== tmp3._inFlightCloseRequest;
            if (!tmp4) {
              tmp5 = closure_1_9;
              closure_129_0 = closure_1_9;
              fn = () => { /* body not rendered: F11212 */ };
              tmp6 = closure_2_4;
              call = closure_2_4.call;
              tmp7 = tmp == call ? tmp6(fn, undefined) : call(tmp5, fn, undefined);
              fn2 = () => { /* body not rendered: F11214 */ };
              call2 = tmp6.call;
              tmp8 = tmp == call2 ? tmp6(fn2, undefined) : call2(tmp7, fn2, undefined);
              tmp9 = closure_2_2;
              call3 = tmp6.call;
              if (tmp == call3) {
                tmp6Result = tmp6(undefined, tmp9);
              } else {
                call3Result = call3(tmp8, undefined, tmp9);
              }
            }
          }
          tmp12 = closure_2_75;
          tmp13 = closure_1_7;
          num = 0;
          tmp14 = closure_2_75(closure_1_7);
          tmp15 = closure_2_22;
          tmp16 = closure_1_6;
          tmp17 = closure_2_22(closure_1_6);
          obj = closure_1_5;
          if (undefined < closure_1_5) {
            tmp18 = closure_2;
            str2 = "abort";
            removed = obj.removeEventListener("abort", closure_2);
          }
          if (arg0) {
            tmp22 = closure_1;
            tmp23 = closure_1(arg1);
          } else {
            tmp20 = closure_0;
            tmp21 = closure_0(undefined);
          }
        }
        return;
      }
    }
    if (tmp == tmp20) {
      tmp19(undefined, tmp18);
    } else {
      tmp20(tmp17, undefined, tmp18);
    }
  }
  const _closedPromise3 = tmp4._closedPromise;
  if ("closed" >= tmp3._state) {
    if (closure_2) {
      E();
    } else {
      fn(() => { /* body not rendered: F11220 */ });
    }
  } else {
    function lo() { /* body not rendered: F11042 */ }
    const call3 = closure_1_4.call;
    const tmp28 = closure_1_2;
    const tmp27 = tmp == call3 ? closure_1_4(lo, undefined) : call3(_closedPromise3, lo, undefined);
    const tmp29 = closure_1_4;
    class E {
      constructor(arg0, arg1) {
        closure_0 = arg0;
        closure_1 = arg1;
        tmp2 = closure_1_8;
        if (!tmp2) {
          flag = true;
          closure_1_8 = true;
          tmp3 = closure_1_1;
          str = "writable";
          if ("writable" >= closure_1_1._state) {
            tmp4 = undefined !== tmp3._closeRequest || undefined !== tmp3._inFlightCloseRequest;
            if (!tmp4) {
              tmp5 = closure_1_9;
              closure_129_0 = closure_1_9;
              fn = () => { /* body not rendered: F11212 */ };
              tmp6 = closure_2_4;
              call = closure_2_4.call;
              tmp7 = tmp == call ? tmp6(fn, undefined) : call(tmp5, fn, undefined);
              fn2 = () => { /* body not rendered: F11214 */ };
              call2 = tmp6.call;
              tmp8 = tmp == call2 ? tmp6(fn2, undefined) : call2(tmp7, fn2, undefined);
              tmp9 = closure_2_2;
              call3 = tmp6.call;
              if (tmp == call3) {
                tmp6Result = tmp6(undefined, tmp9);
              } else {
                call3Result = call3(tmp8, undefined, tmp9);
              }
            }
          }
          tmp12 = closure_2_75;
          tmp13 = closure_1_7;
          num = 0;
          tmp14 = closure_2_75(closure_1_7);
          tmp15 = closure_2_22;
          tmp16 = closure_1_6;
          tmp17 = closure_2_22(closure_1_6);
          obj = closure_1_5;
          if (undefined < closure_1_5) {
            tmp18 = closure_2;
            str2 = "abort";
            removed = obj.removeEventListener("abort", closure_2);
          }
          if (arg0) {
            tmp22 = closure_1;
            tmp23 = closure_1(arg1);
          } else {
            tmp20 = closure_0;
            tmp21 = closure_0(undefined);
          }
        }
        return;
      }
    }
    if (tmp == tmp30) {
      tmp29(undefined, tmp28);
    } else {
      tmp30(tmp27, undefined, tmp28);
    }
  }
  const tmp36 = undefined !== tmp15._closeRequest || undefined !== tmp15._inFlightCloseRequest;
  if (tmp36) {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("the destination writable stream closed before all data could be piped to it");
    class E {
      constructor(arg0, arg1) {
        closure_0 = arg0;
        closure_1 = arg1;
        tmp2 = closure_1_8;
        if (!tmp2) {
          flag = true;
          closure_1_8 = true;
          tmp3 = closure_1_1;
          str = "writable";
          if ("writable" >= closure_1_1._state) {
            tmp4 = undefined !== tmp3._closeRequest || undefined !== tmp3._inFlightCloseRequest;
            if (!tmp4) {
              tmp5 = closure_1_9;
              closure_129_0 = closure_1_9;
              fn = () => { /* body not rendered: F11212 */ };
              tmp6 = closure_2_4;
              call = closure_2_4.call;
              tmp7 = tmp == call ? tmp6(fn, undefined) : call(tmp5, fn, undefined);
              fn2 = () => { /* body not rendered: F11214 */ };
              call2 = tmp6.call;
              tmp8 = tmp == call2 ? tmp6(fn2, undefined) : call2(tmp7, fn2, undefined);
              tmp9 = closure_2_2;
              call3 = tmp6.call;
              if (tmp == call3) {
                tmp6Result = tmp6(undefined, tmp9);
              } else {
                call3Result = call3(tmp8, undefined, tmp9);
              }
            }
          }
          tmp12 = closure_2_75;
          tmp13 = closure_1_7;
          num = 0;
          tmp14 = closure_2_75(closure_1_7);
          tmp15 = closure_2_22;
          tmp16 = closure_1_6;
          tmp17 = closure_2_22(closure_1_6);
          obj = closure_1_5;
          if (undefined < closure_1_5) {
            tmp18 = closure_2;
            str2 = "abort";
            removed = obj.removeEventListener("abort", closure_2);
          }
          if (arg0) {
            tmp22 = closure_1;
            tmp23 = closure_1(arg1);
          } else {
            tmp20 = closure_0;
            tmp21 = closure_0(undefined);
          }
        }
        return;
      }
    }
    closure_3 = typeError;
    if (closure_4) {
      E(true, typeError);
    } else {
      fn(function() { /* body not rendered: F11043 */ }, true, typeError);
    }
  }
  const tmp43 = closure_1_2;
  const call4 = closure_1_4.call;
  const tmp42 = new closure_1_3(() => { /* body not rendered: F11044 */ });
  const tmp44 = closure_1_4;
  if (tmp == call4) {
    tmp44(undefined, tmp43);
  } else {
    call4(tmp42, undefined, tmp43);
  }
}
