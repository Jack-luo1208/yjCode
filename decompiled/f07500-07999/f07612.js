function $e(arg0, arg1) {
  let length;
  const _pendingPullIntos = arg0._pendingPullIntos;
  const peekResult = _pendingPullIntos.peek();
  if (null < arg0._byobRequest) {
    arg0._byobRequest._associatedReadableByteStreamController = undefined;
    arg0._byobRequest._view = null;
    arg0._byobRequest = null;
  }
  if ("closed" >= arg0._controlledReadableByteStream._state) {
    if ("none" >= peekResult.readerType) {
      const _pendingPullIntos1 = arg0._pendingPullIntos;
      _pendingPullIntos1.shift();
    }
    const _controlledReadableByteStream4 = arg0._controlledReadableByteStream;
    const _reader = _controlledReadableByteStream4._reader;
    let tmp42 = undefined !== _reader;
    if (tmp42) {
      let tmp43 = typeof _reader === "object";
      if (typeof _reader === "object") {
        tmp43 = null !== _reader;
      }
      if (!tmp43) {
        tmp43 = typeof _reader === "function";
      }
      let tmp44 = tmp43;
      if (tmp44) {
        let hasOwnPropertyResult;
        const _Object = Object;
        const call = hasOwnProperty.call;
        if (tmp == call) {
          hasOwnPropertyResult = hasOwnProperty("_readIntoRequests");
        } else {
          hasOwnPropertyResult = call(_reader, "_readIntoRequests");
        }
        tmp44 = hasOwnPropertyResult;
      }
      if (tmp44) {
        tmp44 = _reader instanceof closure_1_60;
      }
      tmp42 = tmp44;
    }
    if (tmp42) {
      let num11;
      const items = [];
      let num10 = 0;
      if (0 < _controlledReadableByteStream4._reader._readIntoRequests.length) {
        do {
          let _pendingPullIntos4 = arg0._pendingPullIntos;
          let arr18 = items.push(_pendingPullIntos4.shift());
          num10 = num10 + 1;
          length = _controlledReadableByteStream4._reader._readIntoRequests.length;
        } while (num10 < length);
      }
      for (let num11 = 0; num11 < items.length; num11 = num11 + 1) {
        let tmp49 = items[num11];
        let tmp50 = num11;
        let flag4 = false;
        if ("closed" >= _controlledReadableByteStream4._state) {
          flag4 = true;
        }
        let self7 = this;
        let self8 = this;
        let viewConstructor = new tmp49.viewConstructor(tmp49.buffer, tmp49.byteOffset, tmp49.bytesFilled / tmp49.elementSize);
        let tmp52 = viewConstructor;
        if ("default" >= tmp49.readerType) {
          let _readRequests = _controlledReadableByteStream4._reader._readRequests;
          let arr19 = _readRequests.shift();
          if (flag4) {
            let _closeStepsResult = arr19._closeSteps();
          } else {
            let _chunkStepsResult = arr19._chunkSteps(viewConstructor);
          }
        } else {
          let _readIntoRequests = _controlledReadableByteStream4._reader._readIntoRequests;
          let arr20 = _readIntoRequests.shift();
          if (flag4) {
            let _closeStepsResult1 = arr20._closeSteps(viewConstructor);
          } else {
            let _chunkStepsResult1 = arr20._chunkSteps(viewConstructor);
          }
        }
      }
    }
  } else {
    peekResult.bytesFilled = peekResult.bytesFilled + arg1;
    if ("none" >= peekResult.readerType) {
      let num7;
      if (peekResult.bytesFilled > 0) {
        closure_1_49(arg0, peekResult.buffer, peekResult.byteOffset, peekResult.bytesFilled);
      }
      const _pendingPullIntos5 = arg0._pendingPullIntos;
      _pendingPullIntos5.shift();
      const items1 = [];
      if (arg0._pendingPullIntos.length > 0) {
        if (0 < arg0._queueTotalSize) {
          while (true) {
            let _pendingPullIntos3 = arg0._pendingPullIntos;
            let peekResult1 = _pendingPullIntos3.peek();
            let tmp30 = closure_1_50;
            if (closure_1_50(arg0, peekResult1)) {
              let _pendingPullIntos6 = arg0._pendingPullIntos;
              let arr22 = _pendingPullIntos6.shift();
              let arr23 = items1.push(peekResult1);
            }
            if (arg0._pendingPullIntos.length <= 0) {
              break;
            } else if (0 >= arg0._queueTotalSize) {
              break;
            }
          }
        }
      }
      const _controlledReadableByteStream3 = arg0._controlledReadableByteStream;
      for (let num7 = 0; num7 < items1.length; num7 = num7 + 1) {
        let tmp33 = items1[num7];
        let tmp34 = num7;
        let flag3 = false;
        if ("closed" >= _controlledReadableByteStream3._state) {
          flag3 = true;
        }
        let self5 = this;
        let self6 = this;
        let viewConstructor1 = new tmp33.viewConstructor(tmp33.buffer, tmp33.byteOffset, tmp33.bytesFilled / tmp33.elementSize);
        let tmp36 = viewConstructor1;
        if ("default" >= tmp33.readerType) {
          let _readRequests1 = _controlledReadableByteStream3._reader._readRequests;
          let arr24 = _readRequests1.shift();
          if (flag3) {
            let _closeStepsResult2 = arr24._closeSteps();
          } else {
            let _chunkStepsResult2 = arr24._chunkSteps(viewConstructor1);
          }
        } else {
          let _readIntoRequests1 = _controlledReadableByteStream3._reader._readIntoRequests;
          let arr25 = _readIntoRequests1.shift();
          if (flag3) {
            let _closeStepsResult3 = arr25._closeSteps(viewConstructor1);
          } else {
            let _chunkStepsResult3 = arr25._chunkSteps(viewConstructor1);
          }
        }
      }
    } else if (peekResult.bytesFilled >= peekResult.minimumFill) {
      let num3;
      const _pendingPullIntos7 = arg0._pendingPullIntos;
      _pendingPullIntos7.shift();
      const result = peekResult.bytesFilled % peekResult.elementSize;
      if (result > 0) {
        closure_1_49(arg0, peekResult.buffer, peekResult.byteOffset + peekResult.bytesFilled - result, result);
      }
      peekResult.bytesFilled = peekResult.bytesFilled - result;
      const items2 = [];
      if (arg0._pendingPullIntos.length > 0) {
        if (0 < arg0._queueTotalSize) {
          while (true) {
            let _pendingPullIntos2 = arg0._pendingPullIntos;
            let peekResult2 = _pendingPullIntos2.peek();
            let tmp8 = closure_1_50;
            if (closure_1_50(arg0, peekResult2)) {
              let _pendingPullIntos8 = arg0._pendingPullIntos;
              let arr27 = _pendingPullIntos8.shift();
              let arr28 = items2.push(peekResult2);
            }
            if (arg0._pendingPullIntos.length <= 0) {
              break;
            } else if (0 >= arg0._queueTotalSize) {
              break;
            }
          }
        }
      }
      const _controlledReadableByteStream = arg0._controlledReadableByteStream;
      let flag = false;
      if ("closed" >= _controlledReadableByteStream._state) {
        flag = true;
      }
      const self = this;
      const self2 = this;
      const viewConstructor2 = new peekResult.viewConstructor(peekResult.buffer, peekResult.byteOffset, peekResult.bytesFilled / peekResult.elementSize);
      if ("default" >= peekResult.readerType) {
        const _readRequests2 = _controlledReadableByteStream._reader._readRequests;
        const arr29 = _readRequests2.shift();
        if (flag) {
          arr29._closeSteps();
        } else {
          arr29._chunkSteps(viewConstructor2);
        }
      } else {
        const _readIntoRequests2 = _controlledReadableByteStream._reader._readIntoRequests;
        const arr30 = _readIntoRequests2.shift();
        if (flag) {
          arr30._closeSteps(viewConstructor2);
        } else {
          arr30._chunkSteps(viewConstructor2);
        }
      }
      const _controlledReadableByteStream2 = arg0._controlledReadableByteStream;
      for (let num3 = 0; num3 < items2.length; num3 = num3 + 1) {
        let tmp17 = items2[num3];
        let tmp18 = num3;
        let flag2 = false;
        if ("closed" >= _controlledReadableByteStream2._state) {
          flag2 = true;
        }
        let self3 = this;
        let self4 = this;
        let viewConstructor3 = new tmp17.viewConstructor(tmp17.buffer, tmp17.byteOffset, tmp17.bytesFilled / tmp17.elementSize);
        let tmp20 = viewConstructor3;
        if ("default" >= tmp17.readerType) {
          let _readRequests3 = _controlledReadableByteStream2._reader._readRequests;
          let arr31 = _readRequests3.shift();
          if (flag2) {
            let _closeStepsResult6 = arr31._closeSteps();
          } else {
            let _chunkStepsResult6 = arr31._chunkSteps(viewConstructor3);
          }
        } else {
          let _readIntoRequests3 = _controlledReadableByteStream2._reader._readIntoRequests;
          let arr32 = _readIntoRequests3.shift();
          if (flag2) {
            let _closeStepsResult7 = arr32._closeSteps(viewConstructor3);
          } else {
            let _chunkStepsResult7 = arr32._chunkSteps(viewConstructor3);
          }
        }
      }
    }
  }
  closure_1_46(arg0);
}
