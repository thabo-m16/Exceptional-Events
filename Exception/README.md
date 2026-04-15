This application displays all types of exceptions 

EXCEPTION TYPES:
Exceptions develop when a problem happens in the execution of the application.
The exception gets triggered when the normal logical flow of the application
is disrupted and an abnormal interruption occurs with an unforeseen behaviour.
These disruptions need to be handled.

REASONS WHY EXCEPTIONS CAN OCCUR:
- User has typed in incorrect format of valid data.
- A file open cannot be opened.
- Disruption of network communications.

Most exceptions are caused by user errors, programmers restricting code logic
where not needed and resources that have failed physically. These exceptions 
are mainly handled by the try-catch statement.

NULL POINTER EXCEPTION:
A null pointer exception is an exception that points to the reference of the
variable. This is thrown when an application attempts to call a null where
the object has been created.

NUMBER FORMAT EXCEPTION:
This exception is thrown when an application has attempted to convert numerical
value from a string, but the value contained in the string is not in the right 
format.

ILLEGAL ARGUMENT EXCEPTION:
The illegal argument exception would usually indicate a bug in the application.
The approach would be to fix the bug, by refactoring the code. When using this
exception in code, it's used with values when values are outside the acceptable
limitations. If a method or a constructor is not allowed to accept a null, then 
throw the exception. It is more like a condition loop.

RUNTIME EXCEPTION:
The runtime exception is the superclass to exceptions and this exception can be
thrown during normal operation. This exception and subclasses are unchecked. The
meaning for the unchecked exceptions is they do not need to be declared by being 
placed inside a method or a constructors throw clause. They have the ability to 
be thrown by the execution of the method or constructor outside of the method of
constructor perimeter.

ILLEGAL STATE EXCEPTION:
The illegal statement exception will be triggered when an illegal or inappropriate
method fires. The statement could trigger from either the Java Runtime Environment 
or from a Java Application and this triggers the illegal statement for a certain
requested operation.

NO SUCH METHOD EXCEPTION:
The no such method exception, used dynamically when a method is called from a class
and method in the class does not exist.

CLASS CAST EXCEPTION:
The class cast exception, which indicates that code has tried to cast an object to
a subclass that is not an instance. Casting can be described as taking an object of 
a particular data type and 'turning it into' another object of the same data type.

EXCEPTION:
This exception would catch any exception when placed and is also used in exception 
handling. This exception is not limited to a particular exception being caught.


PARSE EXCEPTION:
The parse exception would only catch an error if an object being processed cannot
be processed completely, then the parse exception would occur.


