function xe(arg0, arg1) {
  let buffer;
  let byteLength;
  let byteOffset;
  const _controlledReadableByteStream = arg0._controlledReadableByteStream;
  if (!arg0._closeRequested) {
    if ("readable" >= _controlledReadableByteStream._state) {
      ({ buffer, byteOffset, byteLength } = arg1);
      if (closure_1_31(buffer)) {
        const _TypeError2 = TypeError;
        const self9 = this;
        const self10 = this;
        const typeError = new TypeError("chunk's buffer is detached and so cannot be enqueued");
        throw typeError;
      } else {
        const tmp3 = closure_1_30(buffer);
        if (arg0._pendingPullIntos.length > 0) {
          const _pendingPullIntos2 = arg0._pendingPullIntos;
          const peekResult = _pendingPullIntos2.peek();
          if (closure_1_31(peekResult.buffer)) {
            const _TypeError = TypeError;
            const self7 = this;
            const self8 = this;
            const typeError1 = new TypeError("The BYOB request's buffer has been detached and so cannot be filled with an enqueued chunk");
            throw typeError1;
          } else {
            if (null < arg0._byobRequest) {
              arg0._byobRequest._associatedReadableByteStreamController = undefined;
              arg0._byobRequest._view = null;
              arg0._byobRequest = null;
            }
            peekResult.buffer = closure_1_30(peekResult.buffer);
            if ("none" >= peekResult.readerType) {
              if (peekResult.bytesFilled > 0) {
                closure_1_49(arg0, peekResult.buffer, peekResult.byteOffset, peekResult.bytesFilled);
              }
              const _pendingPullIntos1 = arg0._pendingPullIntos;
              _pendingPullIntos1.shift();
            }
          }
        }
        const _reader = _controlledReadableByteStream._reader;
        let tmp10 = undefined !== _reader;
        if (tmp10) {
          let tmp11 = typeof _reader === "object";
          if (typeof _reader === "object") {
            tmp11 = null !== _reader;
          }
          if (!tmp11) {
            tmp11 = typeof _reader === "function";
          }
          let tmp12 = tmp11;
          if (tmp12) {
            let hasOwnPropertyResult;
            const _Object = Object;
            const call = hasOwnProperty.call;
            if (tmp == call) {
              hasOwnPropertyResult = hasOwnProperty("_readRequests");
            } else {
              hasOwnPropertyResult = call(_reader, "_readRequests");
            }
            tmp12 = hasOwnPropertyResult;
          }
          if (tmp12) {
            tmp12 = _reader instanceof closure_1_29;
          }
          tmp10 = tmp12;
        }
        if (tmp10) {
          const _reader3 = arg0._controlledReadableByteStream._reader;
          if (_reader3._readRequests.length > 0) {
            while (0 < arg0._queueTotalSize) {
              let _readRequests = _reader3._readRequests;
              let arr12 = _readRequests.shift();
              let _queue = arg0._queue;
              let arr13 = _queue.shift();
              arg0._queueTotalSize = arg0._queueTotalSize - arr13.byteLength;
              if (0 >= arg0._queueTotalSize) {
                if (arg0._closeRequested) {
                  arg0._pullAlgorithm = undefined;
                  arg0._cancelAlgorithm = undefined;
                  let tmp38 = closure_1_97;
                  let tmp39 = closure_1_97(arg0._controlledReadableByteStream);
                  let _Uint8Array = Uint8Array;
                  let self3 = this;
                  let self4 = this;
                  let uint8Array = new Uint8Array(arr13.buffer, arr13.byteOffset, arr13.byteLength);
                  let tmp41 = uint8Array;
                  let _chunkStepsResult = arr12._chunkSteps(uint8Array);
                  if (_reader3._readRequests.length <= 0) {
                    break;
                  }
                }
              }
              let tmp36 = closure_1_46;
              let tmp37 = closure_1_46(arg0);
            }
          }
          if (0 >= _controlledReadableByteStream._reader._readRequests.length) {
            const _queue1 = arg0._queue;
            const obj1 = { buffer: null, byteOffset: null, byteLength: null };
            obj1.buffer = tmp3;
            obj1.byteOffset = byteOffset;
            obj1.byteLength = byteLength;
            _queue1.push(obj1);
            arg0._queueTotalSize = arg0._queueTotalSize + byteLength;
          } else {
            if (arg0._pendingPullIntos.length > 0) {
              const _pendingPullIntos3 = arg0._pendingPullIntos;
              _pendingPullIntos3.shift();
            }
            const _Uint8Array2 = Uint8Array;
            const self5 = this;
            const self6 = this;
            const uint8Array1 = new Uint8Array(tmp3, byteOffset, byteLength);
            const _readRequests1 = _controlledReadableByteStream._reader._readRequests;
            const arr16 = _readRequests1.shift();
            arr16._chunkSteps(uint8Array1);
          }
        } else {
          const _reader2 = _controlledReadableByteStream._reader;
          let tmp16 = undefined !== _reader2;
          if (tmp16) {
            let tmp17 = typeof _reader2 === "object";
            if (typeof _reader2 === "object") {
              tmp17 = null !== _reader2;
            }
            if (!tmp17) {
              tmp17 = typeof _reader2 === "function";
            }
            let tmp18 = tmp17;
            if (tmp18) {
              let hasOwnProperty2Result;
              const _Object2 = Object;
              const hasOwnProperty2 = Object.prototype.hasOwnProperty;
              const call2 = hasOwnProperty2.call;
              if (tmp == call2) {
                hasOwnProperty2Result = hasOwnProperty2("_readIntoRequests");
              } else {
                hasOwnProperty2Result = call2(_reader2, "_readIntoRequests");
              }
              tmp18 = hasOwnProperty2Result;
            }
            if (tmp18) {
              tmp18 = _reader2 instanceof closure_1_60;
            }
            tmp16 = tmp18;
          }
          const _queue2 = arg0._queue;
          const obj = { buffer: null, byteOffset: null, byteLength: null };
          obj.buffer = tmp3;
          obj.byteOffset = byteOffset;
          obj.byteLength = byteLength;
          _queue2.push(obj);
          arg0._queueTotalSize = arg0._queueTotalSize + byteLength;
          if (tmp16) {
            let num4;
            const items = [];
            if (arg0._pendingPullIntos.length > 0) {
              if (0 < arg0._queueTotalSize) {
                while (true) {
                  let _pendingPullIntos = arg0._pendingPullIntos;
                  let peekResult1 = _pendingPullIntos.peek();
                  let tmp24 = closure_1_50;
                  if (closure_1_50(arg0, peekResult1)) {
                    let _pendingPullIntos4 = arg0._pendingPullIntos;
                    let arr18 = _pendingPullIntos4.shift();
                    let arr19 = items.push(peekResult1);
                  }
                  if (arg0._pendingPullIntos.length <= 0) {
                    break;
                  } else if (0 >= arg0._queueTotalSize) {
                    break;
                  }
                }
              }
            }
            const _controlledReadableByteStream2 = arg0._controlledReadableByteStream;
            for (let num4 = 0; num4 < items.length; num4 = num4 + 1) {
              let tmp27 = items[num4];
              let tmp28 = num4;
              let flag = false;
              if ("closed" >= _controlledReadableByteStream2._state) {
                flag = true;
              }
              let self = this;
              let self2 = this;
              let viewConstructor = new tmp27.viewConstructor(tmp27.buffer, tmp27.byteOffset, tmp27.bytesFilled / tmp27.elementSize);
              let tmp30 = viewConstructor;
              if ("default" >= tmp27.readerType) {
                let _readRequests2 = _controlledReadableByteStream2._reader._readRequests;
                let arr20 = _readRequests2.shift();
                if (flag) {
                  let _closeStepsResult = arr20._closeSteps();
                } else {
                  let _chunkStepsResult2 = arr20._chunkSteps(viewConstructor);
                }
              } else {
                let _readIntoRequests = _controlledReadableByteStream2._reader._readIntoRequests;
                let arr21 = _readIntoRequests.shift();
                if (flag) {
                  let _closeStepsResult1 = arr21._closeSteps(viewConstructor);
                } else {
                  let _chunkStepsResult3 = arr21._chunkSteps(viewConstructor);
                }
              }
            }
          }
        }
        closure_1_46(arg0);
      }
    }
  }
}
