import Vue from 'vue';
// 防止连续多次点击
Vue.directive('dbClick', {
  inserted (el, binding) {
      el.addEventListener('click', function listen(){
        if (!el.disabled) {
          el.disabled = true
          setTimeout(() => {
            el.disabled = false;
          }, binding.value || 1000)
        }
      })
    }
})
// 权限指令 v-authorize="'STUDENTADD','STUDENTEDIT'"
Vue.directive('authorize', {
  inserted: function(el, binding, vnode) {
    var value=binding.value;
    var permissions = JSON.parse(localStorage.getItem('userAuth'));
    if (permissions.indexOf(value)==-1) {
      el.parentElement.removeChild(el);
    }
    /*update(el,binding){
      var value=binding.value
      if(Object.prototype.toString.call(binding.value)==="[object Array]"){
        value=binding.value.join(",")
      }
      if (!Vue.authorize(value,binding.modifiers.and) && el.parentElement!=null) {
        el.parentElement.removeChild(el);
      }
    },
    inserted: function(el, binding, vnode) {
      var value=binding.value
      if(Object.prototype.toString.call(binding.value)==="[object Array]"){
        value=binding.value.join(",")
      }
      if (!Vue.authorize(value,binding.modifiers.and) && el.parentElement!=null) {
        el.parentElement.removeChild(el);
      }
    }*/
  }
});
Vue.directive('loading', {
  bind: (el, binding) => {
    // console.log(binding)
    const tempDiv = document.createElement('div')
    tempDiv.className = 'custom-loading'
    const round = document.createElement('div')
    round.className = 'custom-loading-round'
     
    tempDiv.appendChild(round)
    el.loadingElement = tempDiv
    const curStyle = window.getComputedStyle(el)
    const position = curStyle.position
    const tempDivText = document.createElement('div')
      tempDivText.className = 'custom-loading-text'
      tempDivText.innerText=binding.value.text||""
       
      tempDiv.appendChild(tempDivText)
      el.tempDivText = tempDivText
    // console.error('aaaaaa', el,curStyle)
    // if (position === 'absolute' || position === 'relative') {
    //   el.style.position = position
    // } else {
    //   // el.style.position = 'relative'
    // }
    if (binding.value.value || binding.value==true){
      
      el.appendChild(tempDiv)
    }
     
  },
  update: (el, binding) => {
    if (binding.value.value) {
      if (el.loadingElement.parentNode === null) {
        el.appendChild(el.loadingElement)
      }
      if(el.tempDivText){
        el.tempDivText.innerText=binding.value.text || ""
      }
    } else if(binding.value==true){
      if (el.loadingElement.parentNode === null) {
        el.appendChild(el.loadingElement)
      }
      if(el.tempDivText){
        el.tempDivText.innerText=binding.value.text|| ""
      }
    }else {
      if (el === el.loadingElement.parentNode) {
        el.removeChild(el.loadingElement)
      }
    }

    // if (binding.value.value || binding.value) {
    //   if (el.loadingElement.parentNode === null) {
    //     el.appendChild(el.loadingElement)
    //   }
    //   if(el.tempDivText){
    //     el.tempDivText.innerText=binding.value.text
    //   }
    // } else {
    //   if (el === el.loadingElement.parentNode) {
    //     el.removeChild(el.loadingElement)
    //   }
    // }
  },
  unbind: (el) => {
    if (el.loadingElement.parentNode === el) {
      el.removeChild(el.loadingElement)
    }
    el.loadingElement = null
  }
})
Vue.directive('focus', {
    inserted: function (el) {
        el.focus()
    }

});

