function Pe(arg0) {
  closure_0 = arg0;
  const _controlledReadableByteStream = arg0._controlledReadableByteStream;
  let flag = false;
  if ("readable" >= _controlledReadableByteStream._state) {
    flag = false;
    if (!arg0._closeRequested) {
      flag = false;
      if (arg0._started) {
        const _reader = _controlledReadableByteStream._reader;
        let tmp2 = undefined !== _reader;
        if (tmp2) {
          let tmp3 = typeof _reader === "object";
          if (typeof _reader === "object") {
            tmp3 = null !== _reader;
          }
          if (!tmp3) {
            tmp3 = typeof _reader === "function";
          }
          let tmp4 = tmp3;
          if (tmp4) {
            let hasOwnPropertyResult;
            const _Object = Object;
            const call = hasOwnProperty.call;
            if (tmp == call) {
              hasOwnPropertyResult = hasOwnProperty("_readRequests");
            } else {
              hasOwnPropertyResult = call(_reader, "_readRequests");
            }
            tmp4 = hasOwnPropertyResult;
          }
          if (tmp4) {
            tmp4 = _reader instanceof closure_29;
          }
          tmp2 = tmp4;
        }
        if (!tmp2) {
          const _reader2 = _controlledReadableByteStream._reader;
          let tmp8 = undefined !== _reader2;
          if (tmp8) {
            let tmp9 = typeof _reader2 === "object";
            if (typeof _reader2 === "object") {
              tmp9 = null !== _reader2;
            }
            if (!tmp9) {
              tmp9 = typeof _reader2 === "function";
            }
            let tmp10 = tmp9;
            if (tmp10) {
              let hasOwnProperty2Result;
              const _Object2 = Object;
              const hasOwnProperty2 = Object.prototype.hasOwnProperty;
              const call2 = hasOwnProperty2.call;
              if (tmp == call2) {
                hasOwnProperty2Result = hasOwnProperty2("_readIntoRequests");
              } else {
                hasOwnProperty2Result = call2(_reader2, "_readIntoRequests");
              }
              tmp10 = hasOwnProperty2Result;
            }
            if (tmp10) {
              tmp10 = _reader2 instanceof closure_60;
            }
            tmp8 = tmp10;
          }
          if (!tmp8) {
            const _state = arg0._controlledReadableByteStream._state;
            let tmp14 = null;
            if ("errored" < _state) {
              let num3 = 0;
              if ("closed" < _state) {
                num3 = arg0._strategyHWM - arg0._queueTotalSize;
              }
              tmp14 = num3;
            }
            flag = tmp14 > 0;
          } else {
            flag = true;
          }
        } else {
          flag = true;
        }
      }
    }
  }
  if (flag) {
    if (arg0._pulling) {
      arg0._pullAgain = true;
    } else {
      arg0._pulling = true;
      const fn = function() { /* body not rendered: F10052 */ };
      const fn2 = function() { /* body not rendered: F10053 */ };
      const tmp16 = closure_4;
      const call3 = closure_4.call;
      const _pullAlgorithmResult = arg0._pullAlgorithm();
      const tmp18 = closure_2;
      const call4 = tmp16.call;
      const tmp17 = tmp == call3 ? tmp16(fn, fn2) : call3(_pullAlgorithmResult, fn, fn2);
      if (tmp == call4) {
        tmp16(undefined, tmp18);
      } else {
        call4(tmp17, undefined, tmp18);
      }
    }
  }
}
