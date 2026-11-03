// COMP2850 Portfolio: Week 5
// BankAccount class

package comp2850.banking

abstract class BankAccount(val holder: String) {
    init {
        require(holder.isNotBlank()) { "Account holder must not be blank" }
    }

    var balance = 0
        protected set(value) {
            field = value
        }

    fun deposit(amount: Int) {
        require(amount > 0) { "Deposit amount must be greater than 0" }
        balance += amount
    }

    abstract fun withdraw(amount: Int)
}

class StudentAccount(holder: String) : BankAccount(holder) {
    var overdraft: Int = 0
        set(arg: Int){
            if(arg<=100 && arg>=0){
                field = arg
            }
            else{
                throw IllegalArgumentException()
            }
        }
    fun withdrawalsAllowed(): Boolean{
        if(balance <= -overdraft){
            return false
        }
        else{
            return true
        }
    }

    override fun withdraw(amount: Int){
        if(amount <= 0){
            throw IllegalArgumentException("Withdrawal amount must be greater than 0")
        }
        else if(balance - amount < -overdraft){
            throw IllegalArgumentException("Insufficient funds for withdrawal")
        }
        else{
            balance = balance - amount
        }
    }
    
    override fun toString(): String{
        return "Account for $holder, balance = $balance (overdraft = $overdraft)"
    }

}
