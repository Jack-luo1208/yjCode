function f10963(arg0) {
  let apiKey;
  let baseUrl;
  let chatPath;
  let messages;
  let model;
  let obj17;
  let signal;
  const tmp2 = closure_1_10;
  try {
    if (tmp2 >= 2) {
      closure_1_10 = 3;
      const merged = Object.assign();
    } else if (tmp3 >= 3) {
      if (arg0 >= 1) {
        throw arg1;
      } else if (arg0 >= 2) {
        const obj1 = { value: null, done: true };
        obj1.value = arg1;
        return obj1;
      } else {
        return { value: "JSON", done: "locked" };
      }
    } else {
      while (true) {
        let num7 = 2;
        closure_1_10 = 2;
        let tmp9 = closure_1_9;
        if (0 >= closure_1_9) {
          if (arg0 >= 1) {
            let num30 = 3;
            closure_1_10 = 3;
            throw arg1;
          } else if (arg0 >= 2) {
            let num29 = 3;
            closure_1_10 = 3;
            try {
              let obj16 = { value: null, done: true };
              obj16.value = arg1;
              return obj16;
            }
          } else {
            closure_1_6 = tmp;
            closure_1_5 = obj17;
            let tmp105 = closure_1_0;
            closure_133_0 = undefined;
            closure_133_1 = undefined;
            closure_133_2 = undefined;
            closure_133_3 = undefined;
            closure_133_4 = undefined;
            closure_133_5 = undefined;
            closure_133_6 = undefined;
            closure_133_7 = undefined;
            closure_133_8 = undefined;
            closure_133_9 = undefined;
            closure_133_10 = undefined;
            closure_133_11 = undefined;
            closure_133_12 = undefined;
            closure_133_13 = undefined;
            closure_133_14 = undefined;
            closure_133_15 = undefined;
            closure_133_16 = undefined;
            closure_133_17 = undefined;
            ({ chatPath, apiStyle: closure_133_0, apiKey, signal } = closure_1_0);
            closure_133_1 = signal;
            ({ onContent: closure_133_2, onReasoning: closure_133_3 } = closure_1_0);
            obj17 = { accept: "text/event-stream, application/x-ndjson, application/json", "content-type": "application/json" };
            ({ baseUrl, model, messages } = closure_1_0);
            if (apiKey) {
              let _HermesInternal3 = HermesInternal;
              obj17.authorization = "Bearer " + apiKey;
            }
            closure_1_8 = 1;
            let _fetch = fetch;
            let tmp92 = closure_2_1;
            let request = { method: "POST", headers: null, body: null, signal: null };
            request.headers = obj17;
            let _JSON = JSON;
            let obj18 = { model: null, messages: null, stream: true };
            obj18.model = model;
            obj18.messages = messages;
            let tmp93 = closure_2_1(baseUrl, chatPath);
            obj17 = JSON.stringify(obj18);
            request.body = obj17;
            request.signal = signal;
            chatPath = fetch(tmp93, request);
            closure_1_9 = 2;
            let num28 = 1;
            closure_1_10 = 1;
            try {
              let obj19 = { value: null, done: false };
              obj19.value = chatPath;
              return obj19;
            }
          }
        } else if (1 >= tmp9) {
          let tmp81 = closure_1_5;
          let tmp82 = closure_1_7;
          let tmp83 = closure_1_7;
          closure_1_8 = 0;
          closure_133_18 = closure_1_7;
          chatPath = undefined;
          if (closure_133_1 != null) {
            chatPath = closure_133_1.aborted;
          }
          let tmp84 = closure_1_5;
          if (chatPath) {
            let tmp91 = closure_133_18;
            throw closure_133_18;
          } else {
            let tmp85 = closure_1_6;
            let tmp87 = closure_133_18;
            let _Error = Error;
            chatPath = "network";
            let tmp86 = closure_134_0;
            if (closure_133_18 instanceof Error) {
              let tmp88 = closure_1_5;
              let tmp89 = closure_133_18;
              chatPath = closure_133_18.message;
            }
            let self3 = this;
            let tmp90 = chatPath;
            chatPath = new tmp86(chatPath);
            throw chatPath;
          }
        } else {
          if (2 >= tmp9) {
            if (arg0 >= 1) {
              let num27 = 3;
              closure_1_10 = 3;
              throw arg1;
            } else if (arg0 >= 2) {
              closure_1_8 = 0;
              let num26 = 3;
              closure_1_10 = 3;
              try {
                let obj20 = { value: null, done: true };
                obj20.value = arg1;
                return obj20;
              }
            } else {
              let tmp99 = closure_1_5;
              closure_133_4 = arg1;
              closure_1_8 = 0;
              let tmp100 = closure_133_4;
              chatPath = closure_133_4.ok;
              let tmp101 = closure_1_5;
              if (chatPath) {
                let tmp62 = closure_133_4;
                chatPath = closure_133_4.headers;
                let value = chatPath.get("content-type");
                closure_1_1 = value;
                if (value > null) {
                  closure_1_1 = "";
                }
                let tmp64 = closure_1_5;
                let tmp65 = closure_1_1;
                closure_133_5 = closure_1_1;
                let tmp66 = closure_133_5;
                let tmp67 = closure_1_5;
                chatPath = closure_133_4;
                if (closure_133_5.includes("application/json")) {
                  chatPath = chatPath.json();
                  closure_1_9 = 4;
                  let num25 = 1;
                  closure_1_10 = 1;
                  try {
                    let obj21 = { value: null, done: false };
                    obj21.value = chatPath;
                    return obj21;
                  }
                } else {
                  closure_133_9 = chatPath.body;
                  let tmp68 = closure_133_9;
                  if (tmp68) {
                    let tmp69 = closure_1_5;
                    let tmp70 = closure_133_9;
                    if (typeof closure_133_9.getReader === "function") {
                      let tmp102 = closure_1_5;
                      let tmp103 = closure_133_9;
                      closure_133_11 = closure_133_9.getReader();
                      let _globalThis = globalThis;
                      closure_133_12 = TextDecoder;
                      let tmp104 = closure_133_12;
                      let tmp73 = null;
                      if (closure_133_12) {
                        let tmp71 = closure_1_5;
                        let tmp72 = closure_133_12;
                        let self = this;
                        let self2 = this;
                        tmp73 = new closure_133_12();
                      }
                      let tmp74 = closure_1_5;
                      closure_133_13 = tmp73;
                      closure_133_14 = "";
                    }
                  }
                  let tmp78 = closure_1_5;
                  let tmp79 = closure_133_4;
                  closure_1_9 = 5;
                  let num24 = 1;
                  closure_1_10 = 1;
                  try {
                    let obj22 = { value: null, done: false };
                    obj22.value = tmp80;
                    return obj22;
                  }
                }
              } else {
                let tmp59 = closure_1_6;
                let tmp60 = closure_134_2;
                chatPath = closure_133_4;
                closure_1_9 = 3;
                let num22 = 1;
                closure_1_10 = 1;
                try {
                  chatPath = { value: null, done: false };
                  chatPath.value = tmp61;
                  return chatPath;
                }
              }
            }
          } else if (3 >= tmp9) {
            if (arg0 >= 1) {
              let num21 = 3;
              closure_1_10 = 3;
              throw arg1;
            } else if (arg0 >= 2) {
              let num20 = 3;
              closure_1_10 = 3;
              try {
                let obj23 = { value: null, done: true };
                obj23.value = arg1;
                return obj23;
              }
            } else {
              throw arg1;
            }
          } else if (4 >= tmp9) {
            if (arg0 >= 1) {
              let num19 = 3;
              closure_1_10 = 3;
              throw arg1;
            } else if (arg0 >= 2) {
              let num18 = 3;
              closure_1_10 = 3;
              try {
                let obj24 = { value: null, done: true };
                obj24.value = arg1;
                return obj24;
              }
            } else {
              let tmp97 = closure_1_5;
              closure_133_6 = arg1;
              let tmp98 = closure_133_6;
              let choices = closure_133_6.choices;
              chatPath = undefined;
              if (choices != null) {
                let first = choices[0];
                if (first != null) {
                  let message = first.message;
                  if (message != null) {
                    chatPath = message.reasoning_content;
                  }
                }
              }
              let tmp41 = closure_1_5;
              closure_133_7 = chatPath;
              chatPath = closure_133_7;
              if (chatPath) {
                chatPath = closure_133_3;
                if (closure_133_3 <= null) {
                  let tmp42 = closure_1_5;
                  let tmp43 = closure_133_7;
                  let chatPathResult = chatPath(closure_133_7);
                }
              }
              let tmp45 = closure_1_5;
              let tmp46 = closure_133_6;
              chatPath = closure_133_6.choices;
              let content;
              if (chatPath != null) {
                chatPath = chatPath[0];
                if (chatPath != null) {
                  chatPath = chatPath.message;
                  if (chatPath != null) {
                    content = chatPath.content;
                  }
                }
              }
              closure_1_4 = content;
              if (content > null) {
                let tmp48 = closure_1_5;
                let tmp49 = closure_133_6;
                chatPath = closure_133_6.message;
                let content1;
                if (chatPath != null) {
                  content1 = chatPath.content;
                }
                closure_1_4 = content1;
              }
              let tmp51 = closure_1_4;
              closure_1_3 = closure_1_4;
              if (closure_1_4 > null) {
                let tmp52 = closure_1_5;
                let tmp53 = closure_133_6;
                closure_1_3 = closure_133_6.response;
              }
              let tmp54 = closure_1_3;
              closure_1_2 = closure_1_3;
              if (closure_1_3 > null) {
                closure_1_2 = "";
              }
              let tmp55 = closure_1_5;
              let tmp56 = closure_1_2;
              closure_133_8 = closure_1_2;
              chatPath = closure_133_8;
              if (chatPath) {
                chatPath = closure_133_2;
                let tmp57 = closure_133_8;
                let tmp58 = closure_133_2(closure_133_8);
              }
              let num17 = 3;
              closure_1_10 = 3;
              try {
                return { value: "JSON", done: "locked" };
              }
            }
          } else if (5 >= tmp9) {
            if (arg0 >= 1) {
              let num16 = 3;
              closure_1_10 = 3;
              throw arg1;
            } else if (arg0 >= 2) {
              let num15 = 3;
              closure_1_10 = 3;
              try {
                let obj25 = { value: null, done: true };
                obj25.value = arg1;
                return obj25;
              }
            } else {
              let tmp33 = closure_1_5;
              let tmp34 = closure_1_6;
              closure_133_10 = arg1;
              obj17 = closure_134_3;
              let tmp35 = closure_133_10;
              let _HermesInternal2 = HermesInternal;
              let tmp36 = closure_133_0;
              let tmp37 = closure_133_2;
              let tmp38 = closure_133_3;
              let num13 = 0;
              let tmp39 = closure_134_3("" + closure_133_10 + "\n", closure_133_0, closure_133_2, closure_133_3);
              let num14 = 3;
              closure_1_10 = 3;
              try {
                return { value: "JSON", done: "locked" };
              }
            }
          } else if (arg0 >= 1) {
            let num12 = 3;
            closure_1_10 = 3;
            throw arg1;
          } else if (arg0 >= 2) {
            let num11 = 3;
            closure_1_10 = 3;
            try {
              let obj26 = { value: null, done: true };
              obj26.value = arg1;
              return obj26;
            }
          } else {
            let tmp95 = closure_1_5;
            ({ done: closure_133_15, value: closure_133_16 } = arg1);
            chatPath = closure_133_15;
            let tmp96 = closure_1_5;
            if (closure_133_15) {
              let tmp23 = closure_133_13;
              chatPath = "";
              let tmp22 = closure_133_14;
              if (closure_133_13) {
                let tmp24 = closure_133_13;
                chatPath = closure_133_13.decode();
              }
              let tmp25 = closure_1_5;
              closure_133_14 = tmp22 + chatPath;
              chatPath = closure_133_14;
              if (closure_133_14.trim()) {
                let tmp26 = closure_1_5;
                let tmp27 = closure_1_6;
                obj17 = closure_134_3;
                let tmp28 = closure_133_14;
                let _HermesInternal = HermesInternal;
                let tmp29 = closure_133_0;
                let tmp30 = closure_133_2;
                let tmp31 = closure_133_3;
                let num9 = 0;
                let tmp32 = closure_134_3("" + closure_133_14 + "\n", closure_133_0, closure_133_2, closure_133_3);
              }
              let num10 = 3;
              closure_1_10 = 3;
              try {
                return { value: "JSON", done: "locked" };
              }
            } else {
              chatPath = closure_133_16;
              if (chatPath) {
                let decodeResult;
                chatPath = closure_133_13;
                if (chatPath) {
                  let tmp12 = closure_133_13;
                  let tmp13 = closure_133_16;
                  chatPath = { stream: true };
                  decodeResult = closure_133_13.decode(closure_133_16, chatPath);
                } else {
                  let _Array = Array;
                  let tmp10 = closure_133_16;
                  let arr = Array.from(closure_133_16);
                  let mapped = arr.map(() => { /* body not rendered: F11193 */ });
                  decodeResult = mapped.join("");
                }
                let tmp14 = closure_1_5;
                let tmp15 = closure_1_6;
                closure_133_17 = decodeResult;
                let tmp16 = closure_134_3;
                let tmp17 = closure_133_14;
                let tmp18 = closure_133_17;
                let tmp19 = closure_133_0;
                let tmp20 = closure_133_2;
                let tmp21 = closure_133_3;
                let num8 = 0;
                chatPath = closure_134_3(closure_133_14 + closure_133_17, closure_133_0, closure_133_2, closure_133_3);
                closure_133_14 = chatPath;
              }
            }
          }
          let tmp75 = closure_1_5;
          let tmp76 = closure_133_11;
          closure_1_9 = 6;
          let num23 = 1;
          closure_1_10 = 1;
          try {
            let obj27 = { value: null, done: false };
            obj27.value = tmp77;
            return obj27;
          }
        }
      }
    }
  } catch {}
}
